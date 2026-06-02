package spotifum.menu;

import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.util.*;


/**
 * The type Menu.
 */
public class Menu implements Serializable {
    private List<MenuItem> items;
    private boolean keepRunning;
    private boolean showExitOption;

    /**
     * Instantiates a new Menu.
     *
     * @param items          the items
     * @param showExitOption the show exit option
     */
    public Menu(List<MenuItem> items, boolean showExitOption) {
        this.items = items;
        this.keepRunning = true;
        this.showExitOption = showExitOption;
    }

    /**
     * Display Menu.
     */
    public void display() {

        int boxWidth = 75;
        int cols = 2;
        int colWidth = (boxWidth) / cols;

        String border = "╭" + "─".repeat(boxWidth-2) + "╮";
        String divider = "├" + "─".repeat(boxWidth-2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth-2) + "╯";

        System.out.println(border);
        System.out.println(String.format("│ %-"+(boxWidth+7)+"s │",
                ConsoleColors.CYAN +"\uD83C\uDFB5 MENU"+ConsoleColors.RESET));
        System.out.println(divider);

        List<MenuItem> validItems = items.stream()
                .filter(MenuItem::isValid)
                .toList();

        for (int i = 0; i < validItems.size(); i += cols) {
            StringBuilder line = new StringBuilder("│ ");

            for (int j = 0; j < cols; j++) {
                int idx = i + j;
                if (idx < validItems.size()) {
                    MenuItem item = validItems.get(idx);

                    if (!item.getName().equalsIgnoreCase("exit")) {
                        line.append(ConsoleColors.ORANGE).append(idx + 1).append(". ").append(ConsoleColors.RESET);
                        line.append(item.getName());

                        int itemLength = String.valueOf(idx + 1).length() + 2 + item.getName().length() +1;
                        int spaces = colWidth - itemLength;
                        if (spaces > 0) {
                            line.append(" ".repeat(spaces));
                        }
                    } else {
                        line.append(" ".repeat(colWidth-1));
                    }
                } else {
                    line.append(" ".repeat(colWidth-1));
                }
            }

            int lineLength = line.length() - 2;
            int remaining = boxWidth - 2 - lineLength;
            if (remaining > 0) {
                line.append(" ".repeat(remaining-1));
            }

            System.out.println(line.append("│"));
        }

        boolean hasManualExit = validItems.stream()
                .anyMatch(item -> item.toString().equalsIgnoreCase("exit"));

        if (showExitOption) {
            System.out.println(divider);
            int exitNum = validItems.size() + 1;
            String exitText = ConsoleColors.RESET + exitNum + ". " + ConsoleColors.RED + "exit" + ConsoleColors.RESET;
            System.out.printf("│ %-" + (boxWidth+11) + "s │\n", exitText);
        }

        if (hasManualExit) {
            System.out.println(divider);
            int exitNum = validItems.size();
            String exitLine = String.format("%s%d. %sexit%s", ConsoleColors.RESET, exitNum, ConsoleColors.RED, ConsoleColors.RESET);
            String formattedExitLine = String.format("│ %-"+(boxWidth+11)+"s │", exitLine);
            System.out.println(formattedExitLine);
        }

        System.out.println(bottom);
    }

    private static String stripAnsi(String input) {
        return input.replaceAll("\u001B\\[[;\\d]*m", "");
    }

    /**
     * Gets user choice.
     *
     * @return the user choice
     */
    public int getUserChoice() {
        final String RESET = "\033[0m";
        final String RED = "\033[1;31m";

        Scanner sc = new Scanner(System.in);
        int choice;
        while(true){
            System.out.print("➤ option: ");
            if (sc.hasNextInt()){
                choice = sc.nextInt();
                sc.nextLine();
                if (choice > 0 && choice <= items.size()+1)
                    break;
            } else {
                System.out.print(RESET+"➤ option: "+RESET);
                sc.nextLine();
            }
            System.out.println(RED+"➤ error: invalid option!"+RESET);
        }
        return choice;
    }

    /**
     * Execute selected option Menu.
     */
    public void executeSelectedOption() {
        int choice = getUserChoice();

        if (showExitOption && choice == items.size() + 1) {
            keepRunning = false;
        } else if (choice > 0 && choice <= items.size()) {
            items.get(choice - 1).execute();
        } else {
            System.out.println(ConsoleColors.RED+"error: invalid option!"+ConsoleColors.RESET);
        }
    }

    /**
     * Run Menu.
     */
    public void run(){
        this.keepRunning = true;
        while (keepRunning){
            display();
            executeSelectedOption();
        }
    }

    /**
     * Close Menu.
     */
    public void close(){
        this.keepRunning = false;
    }
}