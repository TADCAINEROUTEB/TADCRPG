public class TADCRPG {
    public static void main(String[] args) {
     String [] CircusMembers = {"Pomni", "Jax", "Zooble", "Gangle", "Ragatha", "Kinger"};
     int[] CircusMembersHealth = {100, 100, 100, 100, 100, 100};
     // Example of a simple NPC attack to any member of the circus
     String NPC = "Gloink";
     System.out.println("A wild " + NPC + " appears!");
     System.out.println(NPC + " attacks " + CircusMembers[2] + "!");
     System.out.println(CircusMembers[2] + " takes 20 damage!");
     System.out.println(CircusMembers[2] + "'s health is now " + (CircusMembersHealth[2] - 20) + "!");
     CircusMembersHealth[2] -= 20; // Update health after attack
     System.out.println(CircusMembers[2] + ": Dang it, " + NPC + "! Just you wait until I get my hands on you!");
     //And that folks, it's a sneak peek of the TADCRPG! Stay tuned for more adventures with the circus members and their battles against various NPCs, see ya next time!  
    }
}