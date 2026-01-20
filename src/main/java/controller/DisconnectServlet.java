@WebServlet("/disconnect")
public class DisconnectServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        
        //lire les donnees envoyees par le formulaire
        String clientId = req.getParameter("clientId");

        //appeler la methode disconnect du broker
        Broker broker = Broker.getInstance();
        broker.disconnect(clientId);

        //redirection vers une page de confirmation(result.jsp)
        req.setAttribute("message", "client deconnecte");
        req.getRequestDispatcher("/result.jsp").forward(req, res);
    }
}