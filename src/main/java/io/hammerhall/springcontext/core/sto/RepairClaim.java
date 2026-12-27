package io.hammerhall.springcontext.core.sto;

/**
 * Ремонт: вещь сломалась, и её просят починить.
 *
 * @param receipt номер чека
 * @param broken  что с ней: {@code отвалилась ручка}
 */
public record RepairClaim(int receipt, String broken) implements Claim {
}
