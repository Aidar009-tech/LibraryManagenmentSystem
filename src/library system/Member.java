package librarysystem;

public class Member {
    private String name;
    private int memberId;
    private String email;
    private boolean active;

    private static int totalMembers = 0;

    public Member() {
        this("Unknown member", 0, "no-email@example.com", true);
    }

    public Member(String name, int memberId, String email, boolean active) {
        this.setName(name);
        this.setMemberId(memberId);
        this.setEmail(email);
        this.setActive(active);
        totalMembers++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            this.name = "Unknown member";
        }
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        if (memberId >= 0) {
            this.memberId = memberId;
        } else {
            this.memberId = 0;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            this.email = "no-email@example.com";
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Returns information based on this member's attributes.
    public String getProfile() {
        return "Name: " + name
                + "\nMember ID: " + memberId
                + "\nEmail: " + email
                + "\nActive: " + (active ? "Yes" : "No");
    }

    // Changes the state of the member.
    public void deactivate() {
        if (active) {
            active = false;
            System.out.println(name + " is now inactive.");
        } else {
            System.out.println(name + " is already inactive.");
        }
    }

    public static int getTotalMembers() {
        return totalMembers;
    }
}
