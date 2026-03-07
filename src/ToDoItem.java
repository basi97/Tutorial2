public class ToDoItem {
    private String description;
    private boolean isDone;

    // TODO Now:
    // Add a constructor to initialize the item with the description, and isDone as false,
    // with a single parameter for the description

    public ToDoItem(String description)
    // constructor takes 1 parameter "description" from the user
    // string is type of parameter, description is name of parameter
    {
        // take users description and store it into the object's field using parameter
        this.description = description; // use this. cause it references the field at the top not the parameter in the method

        isDone = false;
    }
    // Add getters and setters for each field

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    // Booleans are a little different to strings for getting and setting
    // for get: it's "is" + FieldNameWithoutIs
    // for set: it's "set" + FieldNameWithoutIs
    public boolean isDone()
    {
        return isDone;
    }

    public void setDone(boolean isDone)
    {
        this.isDone = isDone;
    }

}