
package workshop3;
import java.util.ArrayList;

class XXXCompetitor{
    private int CompetitorID;
    private Name name;
    private String level;
    private String country;

    public XXXCompetitor(int CompetitorID, Name name, String level, String country){
        setID(CompetitorID);
        this.name = name;
        setlevel(level);
        this.country = country;
    }

    public int getID(){
        return CompetitorID;
    }

    public void setID(int CompetitorID){
        if(CompetitorID >= 0){
            this.CompetitorID = CompetitorID;
        }else{
            System.out.println("Invalid ID");
        }
    }

    public Name getname(){
        return name;
    }

    public void setname(Name name){
        this.name = name;
    }

    public String getlevel(){
        return level;
    }

    public void setlevel(String level){
        if(level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")){
            this.level = level;
        }else{
            System.out.println("Doesnt work");
        }
    }

    public String getcountry(){
        return country;
    }

    public void setcountry(String country){
        this.country = country;
    }

    public double getOverallScore(){
        return 0;
    }

    public double getOverallScore(int[] scores){
        int total = 0;
        for(int score : scores){
            total += score;
        }
        return (double)total / scores.length;
    }

    public double getOverallScore(int[] scores, int[] weights){
        int total = 0;
        int totalWeight = 0;
        for(int i = 0; i < scores.length; i++){
            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }
        return (double)total / totalWeight;
    }

    public void getFullDetails(){
        System.out.println("ID: " + CompetitorID);
        System.out.println("Name: " + name.getFN() + " " + name.getLN());
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
    }
}

class Name{
    private final String firstname;
    private final String lastname;

    public Name(String firstname, String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public String getFN(){
        return firstname;
    }

    public String getLN(){
        return lastname;
    }
}

class BeginnerCompetitor extends XXXCompetitor{
    public BeginnerCompetitor(int id, Name name, String level, String country){
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore(){
        return 60;
    }
}

class IntermediateCompetitor extends XXXCompetitor{
    public IntermediateCompetitor(int id, Name name, String level, String country){
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore(){
        return 75;
    }
}

class AdvancedCompetitor extends XXXCompetitor{
    public AdvancedCompetitor(int id, Name name, String level, String country){
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore(){
        return 90;
    }

    public void extraTraining(){
        System.out.println("Advanced extra training");
    }
}

class CompetitionRules{
    public final void displayRules(){
        System.out.println("Follow all competition rules");
    }
}

class AdvancedRules extends CompetitionRules{
}

class Competitor{
    public void getOverallScore(){
        System.out.println("Competitor score");
    }

    public void getFullDetails(){
        System.out.println("Competitor details");
    }
}

class ArcheryCompetitor extends Competitor{
    @Override
    public void getOverallScore(){
        System.out.println("Archery score");
    }

    public void getArcheryEquipment(){
        System.out.println("Bow and arrows");
    }
}

class EsportsCompetitor extends Competitor{
    @Override
    public void getOverallScore(){
        System.out.println("Esports score");
    }

    public void getGamePlayed(){
        System.out.println("Game played: Valorant");
    }
}

class ShootingCompetitor extends Competitor{
    @Override
    public void getOverallScore(){
        System.out.println("Shooting score");
    }

    public void getShootingDetails(){
        System.out.println("Shooting competition details");
    }
}

public class q1{
    public static void main(String[] args){
        Name n = new Name("Airon", "Pandey");
        XXXCompetitor x = new XXXCompetitor(101, n, "Beginner", "Nepal");

        x.setID(102);
        x.setcountry("India");
        x.setlevel("Advanced");
        x.getFullDetails();

        int[] scores = {80, 90, 70};
        System.out.println("Average: " + x.getOverallScore(scores));

        int[] weights = {2, 2, 3};
        System.out.println("Weighted Average: " + x.getOverallScore(scores, weights));

        XXXCompetitor adv = new AdvancedCompetitor(103, n, "Advanced", "Nepal");
        System.out.println("Overall score: " + adv.getOverallScore());
        ((AdvancedCompetitor)adv).extraTraining();

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        Competitor c = new ArcheryCompetitor();
        c.getOverallScore();

        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(new ArcheryCompetitor());
        competitors.add(new EsportsCompetitor());
        competitors.add(new ShootingCompetitor());

        for(Competitor competitor : competitors){
            competitor.getFullDetails();
            competitor.getOverallScore();
        }

        for(Competitor competitor : competitors){
            if(competitor instanceof ArcheryCompetitor){
                ArcheryCompetitor a = (ArcheryCompetitor)competitor;
                a.getArcheryEquipment();
            }else if(competitor instanceof EsportsCompetitor){
                EsportsCompetitor e = (EsportsCompetitor)competitor;
                e.getGamePlayed();
            }else if(competitor instanceof ShootingCompetitor){
                ShootingCompetitor s = (ShootingCompetitor)competitor;
                s.getShootingDetails();
            }
        }

        Competitor e = new EsportsCompetitor();
        if(e instanceof EsportsCompetitor){
            EsportsCompetitor game = (EsportsCompetitor)e;
            game.getGamePlayed();
        }

        Competitor a = new ArcheryCompetitor();
        try{
            EsportsCompetitor wrong = (EsportsCompetitor)a;
            wrong.getGamePlayed();
        }catch(ClassCastException ex){
            System.out.println("Cannot convert ArcheryCompetitor to EsportsCompetitor");
        }
    }
}
