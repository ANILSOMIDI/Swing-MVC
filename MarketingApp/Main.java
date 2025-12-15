//Main.java
import controller.CampaignController;
import model.CampaignDAO;
import view.CampaignView;

public class Main {
	public static void main(String[] args) {
		CampaignView view = new CampaignView();
		CampaignDAO dao = new CampaignDAO();
		new CampaignController(view, dao);
	}
}