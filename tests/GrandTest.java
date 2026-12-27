package com.jeremykenedy.grandhearth;

import java.util.Arrays;
import java.util.Random;

public final class GrandTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[GrandOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = GrandOptions.SCHEMA[row][2];
    GrandOptions defaults = new GrandOptions(values, new Random(1), false);
    check(
        defaults.scene == 0
            && defaults.volume == 0
            && defaults.thickness == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!GrandOptions.supported(null, "random"));
    check(!GrandOptions.supported("scene", null));
    check(!GrandOptions.supported("scene", "invalid"));
    check(!GrandOptions.supported("randomize_all", "random"));
    check(GrandOptions.supported("randomize_all", "true"));
    check(GrandOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = GrandOptions.SCHEMA[row];
      check(GrandOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(GrandOptions.supported(spec[0], values[row]));
        GrandOptions resolved = new GrandOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      GrandOptions fallback = new GrandOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(GrandOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[0] = "campfire";
    values[1] = "grand";
    values[6] = "full";
    GrandOptions custom = new GrandOptions(values, new Random(0), false);
    check(custom.volume == .45f && custom.scene == 4 && custom.thickness > 1f);
    values[6] = "off";
    values[1] = "slim";
    values[0] = "random";
    values[2] = "random";
    check(new GrandOptions(values, new Random(1), false).thickness < 1f);
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      GrandOptions opts = new GrandOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.scene >= 0 && opts.scene <= 4 && opts.volume == 0f);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    GrandOptions absent = new GrandOptions(null, new Random(5), false);
    GrandOptions older = new GrandOptions(new String[] {"gothic"}, new Random(5), false);
    check(absent.thickness == 1 && older.thickness == 1);
    values[1] = "none";
    check(new GrandOptions(values, new Random(5), false).thickness == 0f);
    values[1] = "slim";
    float slim = new GrandOptions(values, new Random(5), false).thickness;
    values[1] = "grand";
    check(new GrandOptions(values, new Random(5), false).thickness > slim);
    values[7] = "ceramic";
    values[8] = "glass";
    values[12] = "high";
    values[13] = "60";
    values[15] = "graphite";
    GrandOptions tuned = new GrandOptions(values, new Random(5), false);
    check(
        tuned.interior == 5
            && tuned.fuel == 3
            && tuned.detail == 24
            && tuned.frameRate == 60
            && tuned.modernFinish == 5);
    values[0] = "invalid";
    check(new GrandOptions(values, new Random(5), false).scene == 0);
  }
}
