//P3.6

public class Person {
    private String name;
    private String friendNames;

    public Person(String name) {
        this.name = name;
        this.friendNames = "";
    }

    public void befriend(String friendName) {
        if (friendName == null) {
            return;
        }
        friendNames += " " + friendName;
    }

    public void unfriend(String friendName) {
        if (friendName == null || friendNames.isEmpty()) {
            return;
        }

        String temp = friendNames;

        if (temp.equals(friendName)) {
            friendNames = "";
            return; // Задача выполнена, выходим
        }

        temp = temp.replace(" " + friendName, "");

        if (temp.equals(friendNames)) {
            temp = temp.replace(friendName + " ", "");
        }

        friendNames = temp;
    }

    public String getFriendNames() {
        return friendNames;
    }
}