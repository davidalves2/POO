package spotifum.menu;

import java.io.Serializable;

/**
 * The type Menu item.
 */
public class MenuItem implements Serializable {
    /**
     * The interface Pre condition.
     */
    public interface PreCondition{
        /**
         * Validate boolean.
         *
         * @return the boolean
         */
        boolean validate();
    }

    /**
     * The interface Handler.
     */
    public interface Handler{
        /**
         * Execute.
         */
        void execute();
    }

    private String name;
    private PreCondition preCondition;
    private Handler action;

    /**
     * Instantiates a new Menu item.
     *
     * @param name   the name
     * @param action the action
     */
    public MenuItem(String name, Handler action) {
        this.name = name;
        this.action = action;
        this.preCondition = ()->true;
    }

    /**
     * Instantiates a new Menu item.
     *
     * @param name         the name
     * @param preCondition the pre condition
     * @param action       the action
     */
    public MenuItem(String name, PreCondition preCondition, Handler action) {
        this.name = name;
        this.preCondition = preCondition;
        this.action = action;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Execute.
     */
    public void execute() {
        if (preCondition.validate()) {
            action.execute();
        } else {
            System.out.println("Error: Invalid Option");
        }
    }

    /**
     * Is valid boolean.
     *
     * @return the boolean
     */
    public boolean isValid() {
        return preCondition.validate();
    }

    public String toString(){
        return this.name;
    }
}