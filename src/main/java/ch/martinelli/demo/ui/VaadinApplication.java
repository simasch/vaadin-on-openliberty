package ch.martinelli.demo.ui;

import com.vaadin.flow.server.VaadinServlet;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/*", name = "VaadinServlet", asyncSupported = true)
public class VaadinApplication extends VaadinServlet {
}