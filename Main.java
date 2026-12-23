public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist mira = new Artist("Mira", "indie", 2021);
        Song shared = new Song("Zhalgas", aru, 185);
        Song dawn = new Song("Dawn", aru, 150);
        Song river = new Song("River", mira, 204);
        Song snow = new Song("First Snow", mira, 119);

        System.out.println(aru);
        System.out.println(mira);
        System.out.println("Invalid artist: " + new Artist(" ", null, 2027));
        System.out.println("Invalid song: " + new Song(null, null, -1));

        Playlist morning = new Playlist("Morning", 4);
        Playlist evening = new Playlist("Evening", 3);
        morning.add(shared);
        morning.add(dawn);
        morning.add(river);
        evening.add(snow);
        evening.add(shared);

        morning.playAll();
        morning.playAll();
        evening.playAll();
        shared.like();
        shared.like();
        snow.like();
        System.out.println();
        morning.printReport();
        evening.printReport();
        System.out.println("Same song object: " + (morning.get(0) == evening.get(1)));
        System.out.println("Shared plays: " + morning.get(0).getPlays()
                + " in Morning, " + evening.get(1).getPlays() + " in Evening");

        System.out.println();
        evening.moveUp(1);
        System.out.println("After moveUp: " + evening.get(0).getTitle() + " is first");
        System.out.println("Removed: " + morning.remove(1).getTitle());
        morning.printReport();
        System.out.println("Most played: " + morning.mostPlayed().getTitle());

        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("After clearing copy[0], original[0]: " + morning.get(0).getTitle());
    }
}
