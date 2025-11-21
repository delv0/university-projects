//P
public class VotingMachine {
    private int democratVotes;  // Количество голосов за демократов
    private int republicanVotes; // Количество голосов за республиканцев

    public VotingMachine() {
        this.democratVotes = 0;
        this.republicanVotes = 0;
    }

    public void clear() {
        this.democratVotes = 0;
        this.republicanVotes = 0;
    }

    public void voteForDemocrat() {
        this.democratVotes++;
    }

    public void voteForRepublican() {
        this.republicanVotes++;
    }

    public int getDemocratTallies() {
        return democratVotes;
    }


    public int getRepublicanTallies() {
        return republicanVotes;
    }
}


