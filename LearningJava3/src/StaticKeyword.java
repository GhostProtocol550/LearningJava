// thanks to BroCode on yt for the tutorials

 class StaticKeyword {
    public static void main(String[] args){
        Friend friend1 = new Friend("Daniel");
        Friend friend2 = new Friend("Carlos");
        Friend friend3 = new Friend("Tyren");
        Friend friend4 = new Friend("Liam");
        Friend friend5 = new Friend("Wesley");


        System.out.println(Friend.numOfFriends); // when working with static attributes, no need for "this."
        Friend.showFriends();
    }
}

// static = makes a variable or method belong to the class
// - rather than to any specific object
// - commonly used for utility methods or shared resources
