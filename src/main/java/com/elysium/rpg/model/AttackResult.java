package com.elysium.rpg.model;

/**
 * Detail dari satu serangan.
 *
 * @param attacker nama penyerang
 * @param target   nama target
 * @param damage   damage akhir setelah critical dan defense
 * @param critical apakah serangan critical
 * @param killed   apakah target mati setelah serangan ini
 */
public record AttackResult(String attacker, String target, int damage, boolean critical, boolean killed) {

    public String describe() {
        String prefix = critical ? "CRITICAL HIT! " : "";
        return prefix + attacker + " menyerang " + target + "! " + damage + " damage."
                + (killed ? " " + target + " kalah." : "");
    }
}
