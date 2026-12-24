package lk.jiat.wcd.listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import lk.jiat.wcd.store.DataStore;

@WebListener
public class AppBootstrapListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // First touch triggers DataStore.seed().
        DataStore store = DataStore.getInstance();
        sce.getServletContext().setAttribute("dataStore", store);
        sce.getServletContext().log(
                "SecureBank started. Users: buddhima/1234, hiruka/xyz, kehan/abcd, admin/admin");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        sce.getServletContext().log("SecureBank stopped.");
    }
}