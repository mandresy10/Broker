@WebServlet("/subscribe")   
public class SubscribeServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        
        //lire les donnees envoyees par le formulaire
        String client = req.getParameter("clientId");
        String topic = req.getParameter("topic");

        //appeler la methode subscribe du broker
        Broker broker = Broker.getInstance();
        broker.subscribe(client, topic);

        //redirection vers une page de confirmation(result.jsp)
        req.setAttribute("message", "client: " + client + " abonne au topic: " + topic);
        req.getRequestDispatcher("/result.jsp").forward(req, res);
    }
}