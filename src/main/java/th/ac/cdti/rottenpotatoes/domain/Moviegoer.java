package th.ac.cdti.rottenpotatoes.domain;

/** A moviegoer identified by name and email. */
public record Moviegoer(String name, String email) {
  /** Checks that the name is present and the email contains an at sign. */
  public Moviegoer {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
