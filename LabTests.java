public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Mira", "pop", 2018);
        Song s = new Song("River", a, 185);
        Song t = new Song("River", a, 185);
        Song u = new Song("Dawn", a, 10);
        Playlist p = new Playlist("Morning", 3);

        System.out.println("Normal cases");
        check("Artist description", a.toString().equals("Mira (pop, since 2018)"));
        check("Shared artist", s.getArtist() == a && t.getArtist() == a);
        check("Duration", s.duration().equals("3:05"));
        check("Add first song", p.add(s) && p.get(0) == s);
        check("Reject duplicate before full", !p.add(s) && p.getCount() == 1);
        check("Accept equal details on another object", p.add(t) && p.add(u));
        p.playAll();
        check("One play each", s.getPlays() == 1 && t.getPlays() == 1 && u.getPlays() == 1);
        check("First wins tie", p.mostPlayed() == s);
        check("One like per play", t.like() && !t.like() && t.getLikes() == 1);
        t.play();
        check("Fractional rate", t.likeRate() == 0.5);
        check("Most played", p.mostPlayed() == t);
        check("Total seconds", p.totalSeconds() == 380);
        check("Swap", p.moveUp(1) && p.get(0) == t && p.get(1) == s);
        check("Remove middle without gap", p.remove(1) == s && p.get(1) == u && p.getCount() == 2);
        Song[] copy = p.getSongs();
        check("Copy length and identity", copy.length == 2 && copy[0] == t && copy[1] == u);
        copy[0] = null;
        check("Independent slots", p.get(0) == t && copy != p.getSongs());

        System.out.println("Boundary cases");
        check("First debut year", new Artist("A", "B", 1900).isActiveIn(1900));
        check("Last debut year", new Artist("A", "B", 2026).getDebutYear() == 2026);
        check("Before debut", !a.isActiveIn(2017));
        Song one = new Song("One", a, 1);
        check("One second", one.duration().equals("0:01"));
        check("One hour", new Song("Hour", a, 3600).duration().equals("60:00"));
        check("No plays", !one.like() && one.likeRate() == 0.0);
        Playlist q = new Playlist(null, 0);
        check("Empty playlist", q.mostPlayed() == null && q.getSongs().length == 0);
        check("Lower capacity", q.getCapacity() == 1 && q.getName().equals("New playlist"));
        check("Upper capacity", new Playlist("Big", 101).getCapacity() == 100);
        check("Full playlist", q.add(t) && !q.add(s));
        q.playAll();
        check("Shared plays", p.get(0).getPlays() == 3 && q.get(0) == p.get(0));
        check("Remove last and reuse", q.remove(0) == t && q.add(s));

        System.out.println("Invalid cases");
        Artist bad = new Artist(null, " ", 1899);
        check("Unknown artist", bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2026));
        check("Future year", new Artist("A", null, 2027).getDebutYear() == 0);
        Song invalid = new Song(" ", null, 3601);
        check("Missing metadata", invalid.getTitle().equals("Untitled")
                && invalid.getArtist().getName().equals("Unknown artist"));
        check("Unknown length", invalid.getSeconds() == 0 && invalid.duration().equals("-:--"));
        check("Null song", !p.add(null));
        check("Bad lookup", p.get(-1) == null && p.get(2) == null);
        check("Bad removal", p.remove(2) == null && p.getCount() == 2);
        check("Bad move", !p.moveUp(0) && !p.moveUp(2) && p.get(0) == t);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
