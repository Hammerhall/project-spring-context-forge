package io.hammerhall.springcontext.core.auc;

/**
 * Молоток аукциониста.
 *
 * @param wood     из какого дерева
 * @param loudness громкость удара
 * @param engraved что вырезано на ручке
 */
public record Gavel(String wood, int loudness, String engraved) {
}
