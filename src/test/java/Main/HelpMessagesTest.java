package Main;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class HelpMessagesTest {
  @Test
  void testHelpMessages() {
    new HelpMessages(); // coverage
    HelpMessages.helpCommand("help;");
    HelpMessages.helpCommand("help TestDir");
    HelpMessages.helpCommand("help testfile");
    HelpMessages.helpCommand("help TestDir testfile");
    HelpMessages.helpCommand("help TestDir nonexistent");
    HelpMessages.helpCommand("help nonexistent");
    HelpMessages.helpCommand("help a b c");
  }

  @Test
  void testHelpGroupWithSpaces() {
    Session.setPathsAndNamesIntegrationTests();

    String out = captureOutput(() -> HelpMessages.helpCommand("help Test Dir With Spaces;"));
    Assertions.assertTrue(out.contains("Commands in group \"Test Dir With Spaces\""), out);
    Assertions.assertTrue(out.contains("- spacedfile"), out);

    out = captureOutput(() -> HelpMessages.helpCommand("help Test Dir With Spaces spacedfile;"));
    Assertions.assertTrue(out.contains("=== Help: spacedfile ==="), out);
  }

  private static String captureOutput(Runnable r) {
    PrintStream original = System.out;
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    System.setOut(new PrintStream(buffer, true));
    try {
      r.run();
    } finally {
      System.setOut(original);
    }
    return buffer.toString();
  }
}
