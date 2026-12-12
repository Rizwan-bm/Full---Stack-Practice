package Com.java;

public class Playername {

    public static void main(String[] args) {
        new Playername().run();
    }

    private void run() {
        Team obj = new Team("Sri Lanka");
        Player ob = new Player("Mahela", obj);
        ob.display();
    }
}

class Team {
    String teamname;

    public Team(String teamname) {
        this.teamname = teamname;
    }
}

class Player {
    String playername;
    Team team;

    public Player(String playername, Team team) {
        this.playername = playername;
        this.team = team;
    }

    public void display() {
        System.out.println(team.teamname + " " + playername);
    }
}