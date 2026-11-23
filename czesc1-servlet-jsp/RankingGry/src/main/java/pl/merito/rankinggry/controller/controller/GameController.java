package pl.merito.rankinggry.controller.controller;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.rankinggry.controller.model.GameValidator;
import pl.merito.rankinggry.controller.model.Producer;
import pl.merito.rankinggry.controller.model.Game;
import pl.merito.rankinggry.controller.repository.ProducerRepository;
import pl.merito.rankinggry.controller.repository.GameRepository;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@WebServlet(urlPatterns = {"/games", "/games/details", "/games/add"})
public class GameController extends HttpServlet {

    private GameRepository games;
    private ProducerRepository producers;

    @Override
    public void init() throws ServletException {
        super.init();
        ServletContext ctx = getServletContext();

        ProducerRepository producerRepo = (ProducerRepository) ctx.getAttribute("producersRepository");
        GameRepository gameRepo = (GameRepository) ctx.getAttribute("gameRepository");

        this.producers = (producerRepo != null) ? producerRepo : new ProducerRepository();
        this.games = (gameRepo != null) ? gameRepo : new GameRepository();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        switch (req.getServletPath()) {
            case "/games" -> list(req, resp);
            case "/games/details" -> details(req, resp);
            case "/games/add" -> showForm(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if ("/games/add".equals(req.getServletPath())) {
            add(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }

    private void list (HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        req.setAttribute("games", games.findAll());
        forward("games/list", req, resp);
    }

    private void details(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        Optional<Game> game = parseId(req.getParameter("id")).flatMap(games::findById);
        if (game.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono gry. ");
            return;
        }
        req.setAttribute("game", game.get());
        forward("games/details", req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        req.setAttribute("producers", producers.findAll());
        forward("games/form", req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        Map<String, String> errors = GameValidator.validate(req.getParameter("title"), req.getParameter("producerId"), req.getParameter("year"));
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            showForm(req, resp);
            return;
        }
        Producer producer = producers.findById(Long.valueOf(req.getParameter("producerId"))).orElseThrow();
        games.save(new Game(req.getParameter("title").trim(), producer, Integer.parseInt(req.getParameter("year"))));
        resp.sendRedirect(req.getContextPath() + "/games");
    }

    private Optional<Long> parseId(String value) {
        try {
            return Optional.of(Long.valueOf(value));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    private void forward(String view, HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        req.getRequestDispatcher("/WEB-INF/views/" + view +".jsp").forward(req, resp);
    }
}