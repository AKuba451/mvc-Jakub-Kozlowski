package pl.merito.rankinggry.controller.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import pl.merito.rankinggry.controller.model.Game;
import pl.merito.rankinggry.controller.model.Producer;
import pl.merito.rankinggry.controller.repository.GameRepository;
import pl.merito.rankinggry.controller.repository.ProducerRepository;

@WebListener
public class AppInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ProducerRepository producers = new ProducerRepository();
        GameRepository games = new GameRepository();

        Producer EA = producers.save(new Producer(" Electronic Arts "));
        Producer FromSoftware = producers.save(new Producer("FromSoftware"));
        games.save(new Game("EA FC 27", EA, 2026));
        games.save(new Game("Dark Souls III", FromSoftware, 2016));
        games.save(new Game("Elden Ring", FromSoftware,2022 ));

        ServletContext ctx = event.getServletContext();
        ctx.setAttribute("producersRepository", producers);
        ctx.setAttribute("gameRepository", games);
    }
}