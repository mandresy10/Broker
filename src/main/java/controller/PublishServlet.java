@WebServlet("/publish")
public class PublishServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        
        //lire les donnees envoyees par le formulaire
        String topic = req.getParameter("topic");
        String message = req.getParameter("message");

        //appeler la methode publish du broker
        Broker broker = Broker.getInstance();
        broker.publish(topic, message);

        //redirection vers une page de confirmation(result.jsp)
        req.setAttribute("message", "Message publie sur le topic");
        req.getRequestDispatcher("/result.jsp").forward(req, res);
    }
}