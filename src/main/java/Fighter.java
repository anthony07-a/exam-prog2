public class Fighter {
    public String id;
    public String firstname;
    public String lastname;
    public String fightersName;
    public int weight;
    public String title;

    public Fighter(String id, String firstname, String lastname, String fightersName, int weight, String title) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.fightersName = fightersName;
        this.weight = weight;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getFightersName() {
        return fightersName;
    }

    public int getWeight() {
        return weight;
    }

    public String getTitle() {
        return title;
    }
}
