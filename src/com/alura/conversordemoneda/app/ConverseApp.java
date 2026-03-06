package com.alura.conversordemoneda.app;

import com.alura.conversordemoneda.api.PairConversionResponse;
import com.alura.conversordemoneda.domain.Conversion;
import com.alura.conversordemoneda.domain.ConversionHistory;
import com.alura.conversordemoneda.domain.CurrencyPair;
import com.alura.conversordemoneda.service.CurrencyConverterService;
import com.alura.conversordemoneda.ui.ConsoleMenu;

public class ConversorApp {

    public static void main(String[] args) throws Exception {

        ConsoleMenu menu = new ConsoleMenu();
        CurrencyConverterService converterService = new CurrencyConverterService();
        ConversionHistory history = new ConversionHistory();

        while (true) {

            int option = menu.showMenu();

            if (option == 7) {
                break;
            }

            CurrencyPair pair = menu.getCurrencyPair(option);

            double amount = menu.askAmount();

            PairConversionResponse result = converterService.convert(
                    pair.getFrom(),
                    pair.getTo(),
                    amount
            );

            menu.showResult(result);

            history.addConversion(
                    new Conversion(pair.getFrom(), pair.getTo(), amount, result)
            );
        }

        history.printHistory();
    }
}