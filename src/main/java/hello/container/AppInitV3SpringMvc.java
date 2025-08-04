package hello.container;


import hello.spring.HelloConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.context.ApplicationContext;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class AppInitV3SpringMvc implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        System.out.println("AppInitV3SpringMvc.onStartup");

        //스프링 컨테이너 생성
        AnnotationConfigWebApplicationContext ac = new AnnotationConfigWebApplicationContext();

        ac.register(HelloConfig.class);

        //디스페처 서블릿
        DispatcherServlet dispatcherServlet = new DispatcherServlet(ac);

        //서블릿컨테이너에 디스페처 서블릿 등록
        ServletRegistration.Dynamic servlet = servletContext.addServlet("dispatcherV3",dispatcherServlet);
        servlet.addMapping("/");


    }
}
