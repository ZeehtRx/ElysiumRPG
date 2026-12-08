package com.elysium.rpg.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Job dimiliki Player dan menyimpan daftar skill.
 */
public final class Job {
    private final JobType type;
    private final List<Skill> skills;

    public Job(JobType type) {
        this.type = type;
        this.skills = new ArrayList<>();
        initSkills();
    }

    private void initSkills() {
        switch (type) {
            case WARRIOR -> {
                skills.add(new Skill("Slash", "Serangan biasa dengan pedang", 5, 1, 0));
                skills.add(new Skill("Rage Burst", "Serangan dahsyat 2x lipat", 20, 2, 0));
                skills.add(new Skill("Battle Cry", "Memulihkan 30 HP", 15, 0, 30));
            }
            case MAGE -> {
                skills.add(new Skill("Fireball", "Bola api 2x lipat", 15, 2, 0));
                skills.add(new Skill("Ice Lance", "Tombak es 3x lipat", 25, 3, 0));
                skills.add(new Skill("Heal", "Memulihkan 50 HP", 20, 0, 50));
                skills.add(new Skill("Frost", "Membekukan musuh", 15, 2, 0));
            }
            case ARCHER -> {
                skills.add(new Skill("Quick Shot", "Tembakan cepat 1x", 3, 1, 0));
                skills.add(new Skill("Piercing Arrow", "Panah menembus 2x", 15, 2, 0));
                skills.add(new Skill("Focus", "Fokus memulihkan 25 HP", 10, 0, 25));
            }
            case ROGUE -> {
                skills.add(new Skill("Backstab", "Serangan dari belakang 3x lipat", 12, 3, 0));
                skills.add(new Skill("Poison Blade", "Bilah beracun, serangan 2x lipat", 18, 2, 0));
                skills.add(new Skill("Shadow Step", "Menghilang & memulihkan 20 HP", 10, 0, 20));
            }
        }
    }

    public JobType getType() {
        return type;
    }

    public String getDisplayName() {
        return type.getDisplayName();
    }

    public List<Skill> getSkills() {
        return new ArrayList<>(skills);
    }
}
