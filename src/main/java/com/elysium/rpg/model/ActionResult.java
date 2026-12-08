package com.elysium.rpg.model;

/**
 * Hasil dari satu aksi game. Dipakai controller untuk menampilkan pesan.
 *
 * @param success apakah aksi berhasil
 * @param message pesan yang bisa ditampilkan ke pemain
 * @param attack  detail serangan, atau null kalau aksinya bukan serangan
 */
public record ActionResult(boolean success, String message, AttackResult attack) {

    public static ActionResult success(String message) {
        return new ActionResult(true, message, null);
    }

    public static ActionResult failure(String message) {
        return new ActionResult(false, message, null);
    }

    public static ActionResult attack(AttackResult attack, String message) {
        return new ActionResult(true, message, attack);
    }

    public boolean hasAttack() {
        return attack != null;
    }
}
