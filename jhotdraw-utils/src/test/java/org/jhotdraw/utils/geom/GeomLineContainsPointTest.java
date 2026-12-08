package org.jhotdraw.utils.geom;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Characterization test for Geom.lineContainsPoint(double...). It runs before and after the
 * Extract Method refactoring and must give the same results both times.
 */
class GeomLineContainsPointTest {

  private static final double TOLERANCE = 1.0;

  @Test
  void pointExactlyOnDiagonalLineIsFound() {
    assertTrue(Geom.lineContainsPoint(0, 0, 10, 10, 5, 5, TOLERANCE));
  }

  @Test
  void pointCloseToDiagonalLineIsFound() {
    assertTrue(Geom.lineContainsPoint(0, 0, 10, 10, 5, 5.8, TOLERANCE));
  }

  @Test
  void pointTooFarFromDiagonalLineIsNotFound() {
    assertFalse(Geom.lineContainsPoint(0, 0, 10, 10, 5, 7, TOLERANCE));
  }

  @Test
  void pointFarOutsideTheLineBoundsIsNotFound() {
    assertFalse(Geom.lineContainsPoint(0, 0, 10, 10, 50, 50, TOLERANCE));
  }

  @Test
  void pointNearVerticalLineIsFound() {
    assertTrue(Geom.lineContainsPoint(3, 0, 3, 10, 3.5, 6, TOLERANCE));
  }

  @Test
  void pointNearHorizontalLineIsFound() {
    assertTrue(Geom.lineContainsPoint(0, 4, 10, 4, 7, 4.9, TOLERANCE));
  }

  @Test
  void pointNextToTheEndOfAHorizontalLineIsNotFound() {
    assertFalse(Geom.lineContainsPoint(0, 4, 10, 4, 13, 4, TOLERANCE));
  }
}
