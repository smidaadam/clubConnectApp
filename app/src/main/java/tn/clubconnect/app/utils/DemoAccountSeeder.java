package tn.clubconnect.app.utils;

import tn.clubconnect.app.controller.UserController;
import tn.clubconnect.app.dao.UserDAO;

/**
 * Creates predictable accounts for classroom demonstration only.
 * Remove this seeder before publishing a production application.
 */
public final class DemoAccountSeeder {

    private DemoAccountSeeder() {
    }

    public static void seedIfMissing(UserDAO userDAO, UserController userController) {
        if (userDAO.getUserByEmail("admin@clubconnect.tn") == null) {
            userController.createAdminUser(
                    "ClubConnect Administrator",
                    "admin@clubconnect.tn",
                    "Admin@123"
            );
        }

        if (userDAO.getUserByEmail("member@clubconnect.tn") == null) {
            userController.registerUser(
                    "Demo Member",
                    "member@clubconnect.tn",
                    "Member@123",
                    "MEMBER"
            );
        }
    }
}
