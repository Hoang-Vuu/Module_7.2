package controller;

import dao.CurrencyDao;
import javax.swing.JOptionPane;
import java.sql.SQLException;

public class CurrencyController {
    private CurrencyDao currencyDao;

    public CurrencyController() {
        this.currencyDao = new CurrencyDao();
    }

    public double convert(String from, String to, double amount) {
        try {
            double rateFrom = currencyDao.getRateByAbbreviation(from);
            double rateTo = currencyDao.getRateByAbbreviation(to);
            return amount * (rateTo / rateFrom);
        } catch (SQLException e) {
            // Hiển thị lỗi trong GUI thay vì crash
            JOptionPane.showMessageDialog(null,
                    "Error accessing database: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return 0;
        }
    }
}
