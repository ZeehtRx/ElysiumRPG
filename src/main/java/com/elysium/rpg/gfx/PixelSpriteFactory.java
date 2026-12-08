package com.elysium.rpg.gfx;

import com.elysium.rpg.model.Enemy;
import com.elysium.rpg.model.Itemable;
import com.elysium.rpg.model.JobType;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Menyediakan sprite pixel untuk hero, musuh, item, efek, dan background.
 * Memuat asset PNG hasil SpriteCook dari resource dan fallback ke pola teks jika tidak tersedia.
 */
public final class PixelSpriteFactory {
    private static final int SIZE = 32;
    private static final int SCALE = 4;
    private static final String ASSET_BASE = "/com/elysium/rpg/assets/";
    private static final int SPRITE_PAD_X = 6;
    private static final int SPRITE_PAD_Y = 2;
    private static final int[] EFFECT_DX = {-2, 0, 2, 1};
    private static final int[] EFFECT_DY = {2, 0, -2, -1};

    private static final int[] ATTACK_SHIFT = {0, 2, 6, 2};
    private static final int[] CAST_SHIFT = {0, 0, 2, 2};

    private static final Map<String, Image> CACHE = new HashMap<>();
    private static final Map<Character, Color> BASE_PALETTE = colors(
            'S', Color.web("#f0b98a"),
            'H', Color.web("#6b3f2a"),
            'B', Color.web("#cfd8e3"),
            'P', Color.web("#455a64"),
            'F', Color.web("#3e2723"),
            'E', Color.web("#1a1420"),
            'M', Color.web("#e8eef7"),
            'W', Color.web("#8d5524"),
            'A', Color.web("#f5c451"),
            'G', Color.web("#4caf50"),
            'D', Color.web("#2e7d32"),
            'R', Color.web("#d32f2f"),
            'O', Color.web("#1a1420")
    );

    private static final Map<String, String[]> HERO_PATTERNS = new HashMap<>();
    private static final Map<String, String[]> ACCESSORY_PATTERNS = new HashMap<>();
    private static final Map<String, String[]> WEAPON_PATTERNS = new HashMap<>();
    private static final Map<String, String[]> ENEMY_TEMPLATES = new HashMap<>();
    private static final Map<String, String[]> ENEMY_PATTERNS = new HashMap<>();
    private static final Map<String, String[]> ITEM_PATTERNS = new HashMap<>();
    private static final Map<String, String[]> EFFECT_PATTERNS = new HashMap<>();

    private PixelSpriteFactory() {
    }

    static {
        HERO_PATTERNS.put("warrior", rows(
                "...........OOOO...........",
                ".........OOAAAAOO.........",
                "........OAAAAAAAAO........",
                ".......OAAAAAAAAAAO.......",
                ".......OAMMMMMMMMAO.......",
                ".......OAHSSSSSSHAO.......",
                ".......OASShhSShhSAO.......",
                ".......OASSESSSSESAO.......",
                ".......OASSSssSSSSAO.......",
                ".......OASSSsSsSSSAO.......",
                ".......OASSSssssSSAO.......",
                ".........OOssssOO.........",
                "..........OOOOOO..........",
                "......COOMMMMMMMMOOC......",
                ".....CCOMMAAAAAAAMMOCC.....",
                "....CCOMMMAAAAAAAMMMOCC....",
                "...CCOOMMMAAAAAAMMMOOCC....",
                "...CCOOMMMMMMMMMMMMOOCC....",
                "....CCOOMMMAAAAAMMOOCC.....",
                ".....CCOOMMAAAAAMMOCC......",
                "......COOMMMMMMOOC........",
                ".......OOMPPPPPMOO........",
                ".......OOMPPPPPMOO........",
                "........OMPPPPPMO.........",
                "........OPP..PPO..........",
                "........OPP..PPO..........",
                ".......OFFF..FFFO.........",
                "......OFFFF..FFFFO........",
                "......OOOO...OOOO........."
        ));

        HERO_PATTERNS.put("mage", rows(
                "............O.............",
                "...........OAO............",
                "..........OAAAO...........",
                ".........OAAAAAO..........",
                "........OAAAAAAAO.........",
                ".......OAAAAAAAAAO........",
                "......OOAAAAAAAAAOO.......",
                ".....OAAAAAAAAAAAAAO......",
                "......OOGGGGGGGGGOO.......",
                ".......OHSSSSSSSSHO.......",
                ".......OHSShhSShhHO.......",
                ".......OHSESSSSESHO.......",
                ".......OHSSSssSSSSHO......",
                "........OHSSSsSsSSHO......",
                ".........OOssOO...........",
                "..........OOOO............",
                "......OOBBBBBBBBOO........",
                ".....OBBAAAAAABBO.........",
                "....OBBAAAAAAAABBO........",
                "....OBBAAAGGAAABBO........",
                "....OBBAAAGGAAABBO........",
                ".....OBBAAAAAABBO.........",
                "......OBBBBBBBBO..........",
                "......OBBA...ABBO.........",
                ".....OBBA.....ABBO........",
                ".....OBBA.....ABBO........",
                ".....OBBB.....BBBO........",
                "......OOO.....OOO........."
        ));

        HERO_PATTERNS.put("archer", rows(
                "..............O.............",
                ".............OAO............",
                "............OAWAO...........",
                "..........OOAAAAOO..........",
                ".........OAAAAAAAAO.........",
                "........OAAHHHHAAAO.........",
                "........OAHSSSSHAO..........",
                "........OASShhSSAO..........",
                ".......OASESSSSESAO.........",
                "........OASSSssSSAO.........",
                "........OASSsSsSSAO.........",
                ".........OAssssAO...........",
                "..........OOssOO............",
                ".......AAOOOOOOAA...........",
                "......AAAOBBBBOAAA..........",
                ".....AAALOBBBBOLAAA.........",
                "....AAALLLBGBLLLLAAA........",
                "....AAALLLBGBLLLLAAA........",
                ".....AAALOBBBBOLAAA.........",
                "......AAAOBBBBOAAA..........",
                ".......AAOBBBBOAA...........",
                "........OBLLLBO.............",
                ".......OBBPPPPBBO...........",
                ".......OBPPPPPPBO...........",
                ".......OPP....PPO...........",
                ".......OPP....PPO...........",
                "......OFFF....FFFO..........",
                "......OOOO....OOOO.........."
        ));

        HERO_PATTERNS.put("rogue", rows(
                "............OO..............",
                "...........OHHO.............",
                "..........OHHHHO............",
                ".........OHHHHHHO...........",
                "........OHHAAAHHO...........",
                ".......OHHSSSSSHHO..........",
                ".......OHASShhSSAO..........",
                ".......OHASESSSSEAO.........",
                ".......OHASSSssSSAO.........",
                "........OCssssCO............",
                ".........OOssOO.............",
                ".......TTCOOBBOOTT..........",
                "......TTTCBBLBCTTT..........",
                ".....TTCCBBLLBBCCTT.........",
                "....TTCCBBLLGLLBBCCTT.......",
                "....TTCCBBLLGLLBBCCTT.......",
                ".....TTCCBBLLBBCCTT.........",
                "......TTCCBBBBCCTT..........",
                ".......TTCBBBBCTT...........",
                "........OBPPPPBO............",
                "........OBPPPPBO............",
                "........OPP..PPO............",
                "........OPP..PPO............",
                ".......OFFF..FFFO...........",
                ".......OOOO..OOOO..........."
        ));

        ACCESSORY_PATTERNS.put("shield", rows(
                "..OOOO..",
                ".OGGGGO.",
                "OMGAAGMO",
                "OMMAAMMO",
                "OMMAAMMO",
                ".OMMMO.",
                "..OOOO."
        ));
        ACCESSORY_PATTERNS.put("quiver", rows(
                "..WW..",
                ".OWWO.",
                "OMMMMO",
                "OLLLLO",
                "OLLLLO",
                "OLLLLO",
                ".OLLO.",
                "..OO.."
        ));
        ACCESSORY_PATTERNS.put("dagger-left", rows(
                ".....M",
                "....MM",
                "...MM.",
                "..MM..",
                ".MM...",
                "MM....",
                ".W....",
                "W....."
        ));

        WEAPON_PATTERNS.put("warrior", rows(
                "......M",
                ".....MM",
                ".....MM",
                ".....MM",
                ".....MM",
                "....WMM",
                "...WWM.",
                "..WW...",
                ".WW....",
                "W......"
        ));
        WEAPON_PATTERNS.put("mage", rows(
                ".....A",
                "....AA",
                "...WW.",
                "..WW..",
                "..W...",
                "..W...",
                "..W...",
                "..W...",
                "..W..."
        ));
        WEAPON_PATTERNS.put("archer", rows(
                "......M.W",
                ".....MM.W",
                "....MM..W",
                "...MM...W",
                "..MM....W",
                ".MM.....W",
                "MM......W",
                ".MM.....W",
                "..MM....W",
                "...MM...W",
                "....MM..W",
                ".....MM.W",
                "......M.W"
        ));
        WEAPON_PATTERNS.put("rogue", rows(
                ".....M",
                "....MM",
                "...MM.",
                "..MM..",
                ".MM...",
                "MM....",
                ".W....",
                "W....."
        ));

        ENEMY_PATTERNS.put("slime", rows(
                "............OOOOOOOO............",
                "........OOGGGGGGGGGGOO.........",
                "......OOGGGGGGGGGGGGGGOO.......",
                ".....OGGGGGGGGGGGGGGGGGGO......",
                "....OGGHHGGGGGGGGHHGGGGO.......",
                "...OGGGEGGGGGGGGEGGGGO.........",
                "...OGGGGGGGGGGGGGGGGGGO........",
                "...OGGGGGGGGGGGGGGGGGGO........",
                "...OGGGDGGGGGGGGDGGGGO.........",
                "....OGGGGGGGGGGGGGGO...........",
                ".....OOOOOOOOOOOOOO............"
        ));

        ENEMY_PATTERNS.put("humanoid", rows(
                "....O....................O....",
                "....OO..................OO....",
                "....OGO................OGO....",
                ".....OGOO............OOGO.....",
                "......OOGGGGGGGGGGGGOO........",
                ".......OGGGGGGGGGGGGO.........",
                ".......OGGEGGGGEGGGGO.........",
                ".......OGGGGGGGGGGGGO.........",
                "........OOGGGGGGGGOO..........",
                "..........OOOOOOOO............",
                "........OBBBBBBBBBBO..........",
                ".......OBBBAAAAAABBBBO........",
                ".......OBBBAAAAAABBBBO........",
                ".......OBBBBBBBBBBBBBO........",
                "........OBBBBBBBBBBO..........",
                "........OBPPPPPPPPBO..........",
                "........OBPPPPPPPPBO..........",
                "........OBPP....PPBO..........",
                "........OBPP....PPBO..........",
                ".......OFFF......FFFO........."
        ));

        ENEMY_PATTERNS.put("beast", rows(
                "....O..................O......",
                "...OGO................OGO.....",
                "..OGGOO..............OOGGO....",
                "...OGGGGOOOOOOOOOOOOGGGGO.....",
                "....OGGGGGGGGGGGGGGGGGGO......",
                ".....OGGEGGGGGGEGGGGO.........",
                ".....OGGGGGGGGGGGGGGO.........",
                "......OGGGGGGGGGGGGO..........",
                ".......OGGWWWWWWGGO...........",
                "........OOGGGGGGOO............",
                ".......OBBGGGBBBO.............",
                "......OBBBBBBBBBBO............",
                "......OBPPPPPPPPBO............",
                "......OBPP....PPBO............",
                ".....OFFF......FFFO..........."
        ));

        ENEMY_PATTERNS.put("bat", rows(
                "..............................",
                "..OO........................OO",
                ".OBBO......OOOOOO......OBBO...",
                "OBBBBO....OBBBBBBO....OBBBBO..",
                "OBBBBBO..OBBBBBBBBO..OBBBBBO..",
                ".OBBBBOOOBBBEEEEBBBOOOBBBBO...",
                "..OBBBBBBBBEEEBBBBBBBBBBBO....",
                "...OBBBBBBBBBBBBBBBBBBBBO.....",
                "....OOOBBBBBBBBBBBBOOO........",
                ".......OBBBBBBBBBBO...........",
                "........OBBPPPPBBO............",
                ".........OOOOOOOO............."
        ));

        ENEMY_PATTERNS.put("dragon", rows(
                "O............................O",
                "OO.....OOOOOOOO.....OO........",
                ".OOOORRRRRRRRRROOOO...........",
                "..OORRRRRRRRRRRRROO...........",
                "...ORRRRRRRRRRRRRRRO..........",
                "...ORREERRREERRRRO............",
                "...ORRRRRRRRRRRRRRRO..........",
                "..ORRRWWWWWWWWRRRRO...........",
                ".OBRRRRRRRRRRRRRRRBO..........",
                ".OBRRRRRRRRRRRRRRRBO..........",
                "..OBRRRRRRRRRRRRRBO...........",
                "...OBRRRRRRRRRRRBO............",
                "...OPPPPPPPPPPPPO.............",
                "...OPP........PPO.............",
                "..OOO........OOO.............."
        ));

        ENEMY_PATTERNS.put("mimic", rows(
                "..OOOOOOOOOOOOOOOOOOOO........",
                ".OWWWWWWWWWWWWWWWWWWWWO.......",
                "OWWAAAAAWWAAAAAWWWWWWWWO......",
                "OWWAAAAAWWAAAAAWWWWWWWWO......",
                "OWWWWWWWWWWWWWWWWWWWWWWWO.....",
                "OWWEEEEEEEEEEEEEEEEEEWWO......",
                "OWWEWEEWEEWEEWEEWEEWWWO.......",
                "OWWEEEEEEEEEEEEEEEEEEWWO......",
                "OWWWWWWWWWWWWWWWWWWWWWWWO.....",
                ".OWWWWWWWWWWWWWWWWWWWWWO......",
                "..OOOOOOOOOOOOOOOOOOOO........"
        ));

        ENEMY_PATTERNS.put("hawk", rows(
                "............OOOOOO............",
                "..........OOBBBBOOO...........",
                ".........OBBBBBBBBO...........",
                ".......OOOBBBEEBBBOOO.........",
                "......OBBBBBBBBBBBBBO.........",
                ".....OBBWWBBBBBBWWBBO.........",
                "......OBBBBBBBBBBBBO..........",
                ".......OOBBBBBBBBOO...........",
                ".........OBBBBBBO.............",
                "..........OBPPBO..............",
                "..........OPPPO...............",
                ".........OFF..FFO............."
        ));

        ENEMY_TEMPLATES.put("slime", ENEMY_PATTERNS.get("slime"));
        ENEMY_TEMPLATES.put("goblin", ENEMY_PATTERNS.get("humanoid"));
        ENEMY_TEMPLATES.put("orc", ENEMY_PATTERNS.get("humanoid"));
        ENEMY_TEMPLATES.put("zombie", ENEMY_PATTERNS.get("humanoid"));
        ENEMY_TEMPLATES.put("skeleton", ENEMY_PATTERNS.get("humanoid"));
        ENEMY_TEMPLATES.put("wraith", ENEMY_PATTERNS.get("humanoid"));
        ENEMY_TEMPLATES.put("wolf", ENEMY_PATTERNS.get("beast"));
        ENEMY_TEMPLATES.put("spider", ENEMY_PATTERNS.get("beast"));
        ENEMY_TEMPLATES.put("bat", ENEMY_PATTERNS.get("bat"));
        ENEMY_TEMPLATES.put("dragon", ENEMY_PATTERNS.get("dragon"));
        ENEMY_TEMPLATES.put("mimic", ENEMY_PATTERNS.get("mimic"));
        ENEMY_TEMPLATES.put("hawk", ENEMY_PATTERNS.get("hawk"));

        ITEM_PATTERNS.put("potion", rows(
                "................",
                ".....OOOO.......",
                "....OWWWWO......",
                "....OWWWWO......",
                ".....OOOO.......",
                "......WW........",
                "......WW........",
                "....OWRRWO......",
                "...OWRRRRWO.....",
                "...ORRRRRRO.....",
                "...ORRWWRRO.....",
                "...ORRRRRRO.....",
                "...ORRRRRRO.....",
                "..ORRRRRRRO.....",
                "...OOOOOOO......"
        ));
        ITEM_PATTERNS.put("ether", rows(
                "................",
                ".....OOOO.......",
                "....OWWWWO......",
                "....OWWWWO......",
                ".....OOOO.......",
                "......WW........",
                "......WW........",
                "....OWBWBO......",
                "...OWBBBBWO.....",
                "...OBBBBBBO.....",
                "...OBBWWBBO.....",
                "...OBBBBBBO.....",
                "...OBBBBBBO.....",
                "..OBBBBBBBO.....",
                "...OOOOOOO......"
        ));
        ITEM_PATTERNS.put("elixir", rows(
                "................",
                "....OOOOOO......",
                "...OWAAAAWO.....",
                "...OWAAAAWO.....",
                "....OOOOOO......",
                "......WW........",
                "......WW........",
                "....OWRRWO......",
                "...OWRRRRWO.....",
                "...ORRBBBRRO....",
                "...ORRBBRRO.....",
                "...ORRRRRRO.....",
                "...ORRRRRRO.....",
                "..ORRRRRRRO.....",
                "...OOOOOOO......"
        ));
        ITEM_PATTERNS.put("weapon", rows(
                "..........O.....",
                ".........OMO....",
                ".........OMO....",
                ".........OMO....",
                ".........OMO....",
                ".........OMO....",
                ".........OMO....",
                "....O....OMO....",
                "...OWO...OMO....",
                "....OWO..OMO....",
                ".....OWOOMO.....",
                "......OWO.......",
                ".......O........"
        ));
        ITEM_PATTERNS.put("bow", rows(
                "....OO..........",
                "...O..O.........",
                "..O....O........",
                ".O......O.......",
                ".O......O.......",
                ".O......O.......",
                "..O....O........",
                "...O..O.........",
                "....OO..........",
                ".....M..........",
                ".....M..........",
                ".....M..........",
                "......M........."
        ));
        ITEM_PATTERNS.put("staff", rows(
                "......A.........",
                ".....AAA........",
                "....AA.AA.......",
                ".....AAA........",
                "......W.........",
                "......W.........",
                "......W.........",
                "......W.........",
                "......W.........",
                "......W.........",
                "......W........."
        ));
        ITEM_PATTERNS.put("dagger", rows(
                ".......O........",
                "......OM........",
                "......OM........",
                "......OM........",
                "......OM........",
                ".....WOM........",
                "....WW..........",
                "...WW...........",
                "................"
        ));
        ITEM_PATTERNS.put("armor", rows(
                "..OOOOOOOOOO....",
                ".OBBBBBBBBBBO...",
                "OBBAABBAABBBBO..",
                "OBBBAABBAABBBBO.",
                "OBBBBAABBAABBBBO",
                "OBBBBAABBAABBBBO",
                ".OBBBAABBAABBBBO",
                "..OBBBAABBAABBO.",
                "...OBBBAABBAO...",
                "....OBBBBBO.....",
                ".....OBBBO......",
                "......OOO......."
        ));
        ITEM_PATTERNS.put("robe", rows(
                "....OOOOOO......",
                "...OAAAAAAO.....",
                "..OAAAAAAAAO....",
                "..OAAAAAAAAO....",
                "...OAAAAAAO.....",
                "...OAAAAAAO.....",
                "..OAAAAAAAAO....",
                "..OAAAAAAAAO....",
                ".OAAAAAAAAAAO...",
                ".OAAAAAAAAAAO...",
                "..OOOOOOOOOO...."
        ));
        ITEM_PATTERNS.put("chain", rows(
                "..OOOOOOOOOO....",
                ".OMMMMMMMMMO....",
                "OMMMMMMMMMMMO...",
                "OMMOMMOMMOMMO...",
                "OMMMMMMMMMMMO...",
                "OMMOMMOMMOMMO...",
                "OMMMMMMMMMMMO...",
                "OMMOMMOMMOMMO...",
                ".OMMMMMMMMMO....",
                "..OOOOOOOOOO...."
        ));
        ITEM_PATTERNS.put("plate", rows(
                "..OOOOOOOOOO....",
                ".OBBBBBBBBBBO...",
                "OBBMMMMMMMMBBO..",
                "OBBMMMMMMMMBBO..",
                "OBBBBBBBBBBBBO..",
                "OBBMMMMMMMMBBO..",
                "OBBBBBBBBBBBBO..",
                ".OBBBBBBBBBBO...",
                "..OOOOOOOOOO...."
        ));
        ITEM_PATTERNS.put("cloak", rows(
                ".....OOOO.......",
                "....OPPPPO......",
                "...OPPPPPPO.....",
                "..OPPAAAAPPO...",
                "..OPPAAAPPPO....",
                ".OPPAAAAAPPPO...",
                ".OPPAAAAAPPPO...",
                "..OPPAAAPPO.....",
                "..OPPPPPPO......",
                "...OPPPPO.......",
                "....OOOO........"
        ));

        EFFECT_PATTERNS.put("slash0", rows(
                "...........OO...",
                "..........OWWO..",
                ".........OWWWWO.",
                "........OWWWWWWO",
                ".......OWWWWW...",
                "......OWWW......"
        ));
        EFFECT_PATTERNS.put("slash1", rows(
                ".........OO.....",
                "........OWWO....",
                ".......OWWWWO...",
                "......OWWWWWWO..",
                ".....OWWWWW.....",
                "....OWWW........"
        ));
        EFFECT_PATTERNS.put("slash2", rows(
                "......OO........",
                ".....OWWO.......",
                "....OWWWWO......",
                "...OWWWWWWO.....",
                "..OWWWWW........",
                ".OWWW..........."
        ));
        EFFECT_PATTERNS.put("slash3", rows(
                "....OO..........",
                "...OWWO.........",
                "..OWWWWO........",
                ".OWWWWWWO.......",
                "..OWWWW.........",
                "...OWW.........."
        ));

        EFFECT_PATTERNS.put("bolt0", rows(
                "................",
                ".......O........",
                "......OBO.......",
                ".....OBWBO......",
                "......OBO.......",
                ".......O........"
        ));
        EFFECT_PATTERNS.put("bolt1", rows(
                "................",
                ".........O......",
                "........OBO.....",
                ".......OBWBO....",
                "........OBO.....",
                ".........O......"
        ));
        EFFECT_PATTERNS.put("bolt2", rows(
                "................",
                "..........O.....",
                ".........OBO....",
                "........OBWBO...",
                ".........OBO....",
                "..........O....."
        ));
        EFFECT_PATTERNS.put("bolt3", rows(
                "................",
                "...........O....",
                "..........OBO...",
                ".........OBWBO..",
                "..........OBO...",
                "...........O...."
        ));

        EFFECT_PATTERNS.put("heal0", rows(
                ".......G........",
                ".......G........",
                "...G...G...G....",
                "....GGGGG.......",
                "...G.....G......"
        ));
        EFFECT_PATTERNS.put("heal1", rows(
                "......GGG.......",
                "......GGG.......",
                "..GG.GGG.GG.....",
                "...GGGGGGG......",
                "..G.......G....."
        ));
        EFFECT_PATTERNS.put("heal2", rows(
                ".....GGGGG......",
                ".....GGGGG......",
                ".GG..GGGGG..GG..",
                "..GGGGGGGGG.....",
                ".G.........G...."
        ));
        EFFECT_PATTERNS.put("heal3", rows(
                "......GGG.......",
                "......GGG.......",
                "...G..GGG..G....",
                "....GGGGG.......",
                "......G........."
        ));

        EFFECT_PATTERNS.put("impact0", rows(
                ".......A........",
                "......AWA.......",
                ".......A........"
        ));
        EFFECT_PATTERNS.put("impact1", rows(
                "....A..A..A.....",
                ".....AWA........",
                "..A..AWA..A.....",
                ".....AWA........",
                "....A..A..A....."
        ));
        EFFECT_PATTERNS.put("impact2", rows(
                ".A...A...A...A..",
                "..A.A.A.A.A.....",
                "....AWA.........",
                "..A.A.A.A.A.....",
                ".A...A...A...A.."
        ));
        EFFECT_PATTERNS.put("impact3", rows(
                "..A.......A.....",
                "....A...A.......",
                "......W.........",
                "....A...A.......",
                "..A.......A....."
        ));
    }

    public static Image heroSprite(JobType job, String pose, int frame) {
        String spriteKey = job.getSpriteKey();
        String key = "hero:" + spriteKey + ":" + pose + ":" + frame;
        return cached(key, () -> {
            int dx = switch (pose) {
                case "attack" -> ATTACK_SHIFT[Math.floorMod(frame, ATTACK_SHIFT.length)];
                case "cast" -> CAST_SHIFT[Math.floorMod(frame, CAST_SHIFT.length)];
                default -> 0;
            };
            int dy = "idle".equals(pose) ? Math.floorMod(frame, 2) : 0;

            Image png = loadPng("heroes/" + spriteKey + ".png");
            if (png != null) {
                return offsetSprite(png, dx, dy);
            }

            WritableImage image = new WritableImage(SIZE, SIZE);
            Color accent = heroAccentColor(job);
            Map<Character, Color> palette = heroPalette(job);

            String[] body = HERO_PATTERNS.getOrDefault(spriteKey, HERO_PATTERNS.get("warrior"));
            drawCentered(image, body, dx, dy, palette);
            drawAccessory(job, image, dx, dy, palette);

            String weaponKey = switch (job) {
                case MAGE -> "mage";
                case ARCHER -> "archer";
                case ROGUE -> "rogue";
                default -> "warrior";
            };
            int weaponX = dx + 20;
            int weaponY = dy + 6;
            if (job == JobType.ARCHER) {
                weaponX = dx + 17;
                weaponY = dy + 4;
            } else if (job == JobType.ROGUE) {
                weaponX = dx + 20;
                weaponY = dy + 10;
            }
            draw(image, WEAPON_PATTERNS.get(weaponKey), weaponX, weaponY, palette);
            if ("cast".equals(pose)) {
                draw(image, EFFECT_PATTERNS.get("bolt" + Math.floorMod(frame, 4)),
                        dx + 14, dy + 6, boltPalette(accent));
            }
            return image;
        });
    }

    public static List<Image> heroIdleFrames(JobType job) {
        return List.of(heroSprite(job, "idle", 0), heroSprite(job, "idle", 1));
    }

    public static List<Image> heroAttackFrames(JobType job) {
        return List.of(
                heroSprite(job, "attack", 0),
                heroSprite(job, "attack", 1),
                heroSprite(job, "attack", 2),
                heroSprite(job, "attack", 3)
        );
    }

    public static List<Image> heroSkillFrames(JobType job) {
        return List.of(
                heroSprite(job, "cast", 0),
                heroSprite(job, "cast", 1),
                heroSprite(job, "cast", 2),
                heroSprite(job, "cast", 3)
        );
    }

    public static Image enemySprite(Enemy enemy, String pose, int frame) {
        String enemyKey = enemy.getSpriteKey();
        String key = "enemy:" + enemyKey + ":" + pose + ":" + frame;
        return cached(key, () -> {
            int dx = "attack".equals(pose)
                    ? -ATTACK_SHIFT[Math.floorMod(frame, ATTACK_SHIFT.length)] : 0;
            int dy = "idle".equals(pose) ? Math.floorMod(frame, 2) : 0;

            Image png = loadPng("enemies/" + enemyKey + ".png");
            if (png != null) {
                return offsetSprite(png, dx, dy);
            }

            WritableImage image = new WritableImage(SIZE, SIZE);
            String[] pattern = ENEMY_TEMPLATES.getOrDefault(enemyKey, ENEMY_PATTERNS.get("slime"));
            drawCentered(image, pattern, dx, dy, enemyPalette(enemyKey));
            return image;
        });
    }

    public static List<Image> enemyIdleFrames(Enemy enemy) {
        return List.of(enemySprite(enemy, "idle", 0), enemySprite(enemy, "idle", 1));
    }

    public static List<Image> enemyAttackFrames(Enemy enemy) {
        return List.of(
                enemySprite(enemy, "attack", 0),
                enemySprite(enemy, "attack", 1),
                enemySprite(enemy, "attack", 2),
                enemySprite(enemy, "attack", 3)
        );
    }

    public static Image itemIcon(Itemable item) {
        return itemIcon(item.getSpriteKey());
    }

    public static Image itemIcon(String key) {
        String normalized = key == null ? "item" : key.toLowerCase(Locale.ROOT);
        String patternKey = ITEM_PATTERNS.containsKey(normalized) ? normalized : "potion";
        return cached("item:" + patternKey, () -> {
            Image png = loadPng("items/" + patternKey + ".png");
            if (png != null) {
                return png;
            }
            return fromPattern(patternKey + "-icon", upscale(ITEM_PATTERNS.get(patternKey), 2),
                    itemPalette(patternKey));
        });
    }

    public static List<Image> effectFrames(String kind) {
        String normalized = kind == null ? "slash" : kind.toLowerCase(Locale.ROOT);
        List<Image> frames = new java.util.ArrayList<>();
        for (int i = 0; i < 4; i++) {
            frames.add(effectFrame(normalized, i));
        }
        return frames;
    }

    public static Image townBackground(int width, int height) {
        Image png = loadPng("backgrounds/town_bg.png");
        if (png != null) {
            return png;
        }
        String key = "bg:town:" + width + "x" + height;
        return cached(key, () -> {
            WritableImage image = new WritableImage(width, height);
            PixelWriter writer = image.getPixelWriter();
            int gridW = width / SCALE;
            int gridH = height / SCALE;

            fill(writer, image, 0, 0, gridW, 96, Color.web("#27304a"));
            fill(writer, image, 0, 96, gridW, gridH - 96, Color.web("#2f7d4f"));
            fill(writer, image, 0, 118, gridW, 18, Color.web("#9a7b52"));
            fill(writer, image, 30, 96, 52, gridH - 96, Color.web("#8c704c"));

            fill(writer, image, 18, 24, 28, 6, Color.web("#3c4665"));
            fill(writer, image, 24, 18, 20, 6, Color.web("#3c4665"));
            fill(writer, image, 144, 34, 24, 5, Color.web("#3c4665"));

            drawHouse(writer, image, 14, 62, Color.web("#b4443f"), Color.web("#d8c3a5"));
            drawHouse(writer, image, 152, 58, Color.web("#3f6fb4"), Color.web("#c8b18d"));
            drawSign(writer, image, 160, 66);
            drawGate(writer, image, 208, 70);
            drawTree(writer, image, 92, 92);
            drawTree(writer, image, 124, 88);
            drawTree(writer, image, 6, 104);
            return image;
        });
    }

    public static Image battleBackground(int width, int height) {
        Image png = loadPng("backgrounds/battle_bg.png");
        if (png != null) {
            return png;
        }
        String key = "bg:battle:" + width + "x" + height;
        return cached(key, () -> {
            WritableImage image = new WritableImage(width, height);
            PixelWriter writer = image.getPixelWriter();
            int gridW = width / SCALE;
            int gridH = height / SCALE;

            fill(writer, image, 0, 0, gridW, gridH, Color.web("#171a26"));
            fill(writer, image, 0, 112, gridW, gridH - 112, Color.web("#3b342c"));
            fill(writer, image, 0, 108, gridW, 8, Color.web("#5c5145"));

            fill(writer, image, 12, 52, 14, 60, Color.web("#4a5060"));
            fill(writer, image, 214, 52, 14, 60, Color.web("#4a5060"));
            fill(writer, image, 10, 48, 18, 6, Color.web("#646b7d"));
            fill(writer, image, 212, 48, 18, 6, Color.web("#646b7d"));

            fill(writer, image, 18, 44, 4, 8, Color.web("#8d5524"));
            fill(writer, image, 17, 38, 6, 7, Color.web("#ff9800"));
            fill(writer, image, 18, 36, 4, 4, Color.web("#ffd54f"));
            fill(writer, image, 218, 44, 4, 8, Color.web("#8d5524"));
            fill(writer, image, 217, 38, 6, 7, Color.web("#ff9800"));
            fill(writer, image, 218, 36, 4, 4, Color.web("#ffd54f"));
            return image;
        });
    }

    private static Image effectFrame(String kind, int frame) {
        int index = Math.floorMod(frame, 4);
        String key = "effect:" + kind + ":" + index;
        return cached(key, () -> {
            String effectName = switch (kind) {
                case "fire", "ice", "heal", "slash" -> kind;
                default -> null;
            };
            if (effectName != null) {
                Image png = loadPng("effects/" + effectName + ".png");
                if (png != null) {
                    int dx = "slash".equals(effectName) ? EFFECT_DX[index] : 0;
                    int dy = EFFECT_DY[index];
                    return offsetSprite(png, dx, dy);
                }
            }
            return switch (kind) {
                case "fire" -> fromPattern(key, upscale(EFFECT_PATTERNS.get("bolt" + index), 2),
                        boltPalette(Color.web("#ff5722")));
                case "ice" -> fromPattern(key, upscale(EFFECT_PATTERNS.get("bolt" + index), 2),
                        boltPalette(Color.web("#4dd0e1")));
                case "heal" -> fromPattern(key, upscale(EFFECT_PATTERNS.get("heal" + index), 2),
                        colors('G', Color.web("#66bb6a"), 'W', Color.web("#ffffff"), 'A', Color.web("#c8e6c9")));
                case "impact" -> fromPattern(key, upscale(EFFECT_PATTERNS.get("impact" + index), 2),
                        colors('A', Color.web("#ff9800"), 'W', Color.web("#fff3e0"), 'R', Color.web("#d32f2f")));
                default -> fromPattern(key, upscale(EFFECT_PATTERNS.get("slash" + index), 2),
                        colors('W', Color.web("#ffffff"), 'O', Color.web("#1a1420"), 'A', Color.web("#ffd54f")));
            };
        });
    }

    private static Image loadPng(String relativePath) {
        String key = "png:" + relativePath;
        if (CACHE.containsKey(key)) {
            return CACHE.get(key);
        }
        Image loaded = null;
        try (InputStream stream = PixelSpriteFactory.class.getResourceAsStream(ASSET_BASE + relativePath)) {
            if (stream != null) {
                Image candidate = new Image(stream);
                if (!candidate.isError()) {
                    loaded = candidate;
                }
            }
        } catch (IOException ignored) {
            loaded = null;
        }
        CACHE.put(key, loaded);
        return loaded;
    }

    private static Image offsetSprite(Image source, int dx, int dy) {
        int srcW = (int) source.getWidth();
        int srcH = (int) source.getHeight();
        int outW = srcW + SPRITE_PAD_X * 2;
        int outH = srcH + SPRITE_PAD_Y * 2;
        WritableImage target = new WritableImage(outW, outH);
        PixelReader reader = source.getPixelReader();
        PixelWriter writer = target.getPixelWriter();
        if (reader == null) {
            return source;
        }
        int offsetX = SPRITE_PAD_X + dx;
        int offsetY = SPRITE_PAD_Y + dy;
        for (int y = 0; y < srcH; y++) {
            int py = offsetY + y;
            if (py < 0 || py >= outH) {
                continue;
            }
            for (int x = 0; x < srcW; x++) {
                int px = offsetX + x;
                if (px < 0 || px >= outW) {
                    continue;
                }
                int argb = reader.getArgb(x, y);
                if ((argb >>> 24) != 0) {
                    writer.setArgb(px, py, argb);
                }
            }
        }
        return target;
    }

    private static Image cached(String key, java.util.function.Supplier<Image> supplier) {
        Image existing = CACHE.get(key);
        if (existing != null) {
            return existing;
        }
        Image created = supplier.get();
        CACHE.put(key, created);
        return created;
    }

    private static Image fromPattern(String key, String[] rows, Map<Character, Color> palette) {
        return cached("pattern:" + key, () -> {
            WritableImage image = new WritableImage(SIZE, SIZE);
            draw(image, rows, 0, 0, palette);
            return image;
        });
    }

    private static String[] upscale(String[] rows, int factor) {
        String[] result = new String[rows.length * factor];
        for (int y = 0; y < rows.length; y++) {
            StringBuilder scaledRow = new StringBuilder();
            for (int x = 0; x < rows[y].length(); x++) {
                for (int i = 0; i < factor; i++) {
                    scaledRow.append(rows[y].charAt(x));
                }
            }
            for (int i = 0; i < factor; i++) {
                result[y * factor + i] = scaledRow.toString();
            }
        }
        return result;
    }

    private static void drawCentered(WritableImage target, String[] rows, int offsetX, int offsetY,
                                     Map<Character, Color> palette) {
        if (rows == null) {
            return;
        }
        for (String row : rows) {
            if (row == null) {
                continue;
            }
            int left = offsetX + Math.max(0, ((int) target.getWidth() - row.length()) / 2);
            drawRow(target, new String[]{row}, left, offsetY, palette);
            offsetY++;
        }
    }

    private static void draw(WritableImage target, String[] rows, int offsetX, int offsetY,
                             Map<Character, Color> palette) {
        if (rows == null || palette == null) {
            return;
        }
        for (int y = 0; y < rows.length; y++) {
            drawRow(target, new String[]{rows[y]}, offsetX, offsetY + y, palette);
        }
    }

    private static void drawRow(WritableImage target, String[] row, int offsetX, int offsetY,
                                Map<Character, Color> palette) {
        if (row == null || row.length == 0 || row[0] == null || palette == null) {
            return;
        }
        PixelWriter writer = target.getPixelWriter();
        int width = (int) target.getWidth();
        int height = (int) target.getHeight();
        String line = row[0];
        for (int x = 0; x < line.length(); x++) {
            int px = offsetX + x;
            int py = offsetY;
            if (px < 0 || py < 0 || px >= width || py >= height) {
                continue;
            }
            Color color = palette.get(line.charAt(x));
            if (color != null && color.getOpacity() > 0) {
                writer.setColor(px, py, color);
            }
        }
    }

    private static void fill(PixelWriter writer, WritableImage image,
                             int gx, int gy, int gridWidth, int gridHeight, Color color) {
        int x0 = Math.max(0, gx * SCALE);
        int y0 = Math.max(0, gy * SCALE);
        int x1 = Math.min((int) image.getWidth(), (gx + gridWidth) * SCALE);
        int y1 = Math.min((int) image.getHeight(), (gy + gridHeight) * SCALE);
        for (int y = y0; y < y1; y++) {
            for (int x = x0; x < x1; x++) {
                writer.setColor(x, y, color);
            }
        }
    }

    private static void drawHouse(PixelWriter writer, WritableImage image,
                                  int x, int y, Color roof, Color wall) {
        fill(writer, image, x, y, 34, 26, wall);
        fill(writer, image, x - 3, y - 6, 40, 8, roof);
        fill(writer, image, x + 13, y + 14, 8, 12, Color.web("#5d4037"));
        fill(writer, image, x + 5, y + 7, 7, 6, Color.web("#81d4fa"));
        fill(writer, image, x + 22, y + 7, 7, 6, Color.web("#81d4fa"));
    }

    private static void drawSign(PixelWriter writer, WritableImage image, int x, int y) {
        fill(writer, image, x, y, 24, 10, Color.web("#5d4037"));
        fill(writer, image, x + 2, y + 2, 20, 6, Color.web("#f5c451"));
        fill(writer, image, x + 11, y + 9, 2, 8, Color.web("#5d4037"));
    }

    private static void drawGate(PixelWriter writer, WritableImage image, int x, int y) {
        fill(writer, image, x, y, 32, 44, Color.web("#37474f"));
        fill(writer, image, x + 4, y + 6, 24, 38, Color.web("#10151c"));
        fill(writer, image, x - 3, y - 5, 38, 7, Color.web("#546e7a"));
        fill(writer, image, x + 14, y + 20, 4, 4, Color.web("#ff5252"));
    }

    private static void drawTree(PixelWriter writer, WritableImage image, int x, int y) {
        fill(writer, image, x, y, 5, 14, Color.web("#6d4c41"));
        fill(writer, image, x - 6, y - 12, 17, 14, Color.web("#1b5e20"));
        fill(writer, image, x - 3, y - 17, 11, 8, Color.web("#2e7d32"));
    }

    private static void drawAccessory(JobType job, WritableImage image,
                                      int dx, int dy, Map<Character, Color> palette) {
        switch (job) {
            case WARRIOR -> draw(image, ACCESSORY_PATTERNS.get("shield"), dx + 2, dy + 13, palette);
            case ARCHER -> draw(image, ACCESSORY_PATTERNS.get("quiver"), dx + 3, dy + 12, palette);
            case ROGUE -> draw(image, ACCESSORY_PATTERNS.get("dagger-left"), dx + 3, dy + 14, palette);
            default -> {
                // Mage sudah punya siluet khas di pola tubuhnya.
            }
        }
    }

    private static Map<Character, Color> heroPalette(JobType job) {
        Map<Character, Color> palette = new HashMap<>(BASE_PALETTE);
        Map<Character, Color> jobColors = switch (job) {
            case WARRIOR -> colors(
                    'S', Color.web("#f2c19a"), 's', Color.web("#d89b72"),
                    'H', Color.web("#a1662e"), 'h', Color.web("#6d421d"),
                    'A', Color.web("#e53935"), 'a', Color.web("#9b1c1c"),
                    'M', Color.web("#cfd8e3"), 'm', Color.web("#78909c"),
                    'C', Color.web("#b71c1c"), 'c', Color.web("#7f0000"),
                    'B', Color.web("#8d6e63"), 'b', Color.web("#5d4037"),
                    'P', Color.web("#37474f"), 'F', Color.web("#3e2723"),
                    'G', Color.web("#f5c451"), 'E', Color.web("#1a1420"),
                    'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case MAGE -> colors(
                    'S', Color.web("#f2c19a"), 's', Color.web("#d89b72"),
                    'H', Color.web("#4e342e"), 'h', Color.web("#3e2723"),
                    'A', Color.web("#7c4dff"), 'a', Color.web("#4527a0"),
                    'B', Color.web("#5e35b1"), 'b', Color.web("#311b92"),
                    'G', Color.web("#f5c451"), 'P', Color.web("#311b92"),
                    'F', Color.web("#4527a0"), 'E', Color.web("#1a1420"),
                    'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case ARCHER -> colors(
                    'S', Color.web("#f2c19a"), 's', Color.web("#d89b72"),
                    'H', Color.web("#5d4037"), 'h', Color.web("#3e2723"),
                    'A', Color.web("#43a047"), 'a', Color.web("#1b5e20"),
                    'B', Color.web("#5d4037"), 'b', Color.web("#3e2723"),
                    'L', Color.web("#a1887f"), 'G', Color.web("#f5c451"),
                    'M', Color.web("#e8eef7"), 'P', Color.web("#3e2723"),
                    'F', Color.web("#3e2723"), 'E', Color.web("#1a1420"),
                    'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case ROGUE -> colors(
                    'S', Color.web("#f2c19a"), 's', Color.web("#d89b72"),
                    'H', Color.web("#1f242c"), 'h', Color.web("#11151b"),
                    'A', Color.web("#26a69a"), 'a', Color.web("#00796b"),
                    'T', Color.web("#00897b"), 'C', Color.web("#455a64"),
                    'c', Color.web("#2b363f"), 'B', Color.web("#37474f"),
                    'b', Color.web("#263238"), 'L', Color.web("#6d4c41"),
                    'G', Color.web("#f5c451"), 'M', Color.web("#cfd8e3"),
                    'P', Color.web("#263238"), 'F', Color.web("#1c2126"),
                    'E', Color.web("#1a1420"), 'W', Color.web("#ffffff"),
                    'O', Color.web("#0b0e12"));
        };
        palette.putAll(jobColors);
        return palette;
    }

    private static Color heroAccentColor(JobType job) {
        return switch (job) {
            case WARRIOR -> Color.web("#e53935");
            case MAGE -> Color.web("#7c4dff");
            case ARCHER -> Color.web("#43a047");
            case ROGUE -> Color.web("#26a69a");
        };
    }

    private static Map<Character, Color> enemyPalette(String key) {
        return switch (key) {
            case "goblin" -> colors(
                    'G', Color.web("#7cb342"), 'D', Color.web("#558b2f"),
                    'B', Color.web("#5d4037"), 'A', Color.web("#8d6e63"),
                    'E', Color.web("#ffeb3b"), 'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case "orc" -> colors(
                    'G', Color.web("#5d7c3a"), 'D', Color.web("#3e5627"),
                    'B', Color.web("#6d4c41"), 'A', Color.web("#8d6e63"),
                    'E', Color.web("#ff5252"), 'W', Color.web("#ffffff"),
                    'P', Color.web("#3e2723"), 'O', Color.web("#1a1420"));
            case "dragon" -> colors(
                    'R', Color.web("#c62828"), 'B', Color.web("#8e2f2f"),
                    'E', Color.web("#ffeb3b"), 'W', Color.web("#ffffff"),
                    'P', Color.web("#5d1f1f"), 'O', Color.web("#1a1420"));
            case "bat" -> colors(
                    'B', Color.web("#5e35b1"), 'E', Color.web("#ffd54f"),
                    'P', Color.web("#311b92"), 'O', Color.web("#1a1420"));
            case "skeleton" -> colors(
                    'G', Color.web("#e0e0e0"), 'D', Color.web("#9e9e9e"),
                    'B', Color.web("#bdbdbd"), 'A', Color.web("#757575"),
                    'E', Color.web("#ff5252"), 'P', Color.web("#9e9e9e"),
                    'F', Color.web("#e0e0e0"), 'O', Color.web("#1a1420"));
            case "spider" -> colors(
                    'G', Color.web("#4a148c"), 'D', Color.web("#311b92"),
                    'B', Color.web("#6a1b9a"), 'A', Color.web("#8e24aa"),
                    'E', Color.web("#ff5252"), 'W', Color.web("#ffffff"),
                    'P', Color.web("#2e003e"), 'O', Color.web("#1a1420"));
            case "wolf" -> colors(
                    'G', Color.web("#78909c"), 'D', Color.web("#455a64"),
                    'B', Color.web("#546e7a"), 'A', Color.web("#90a4ae"),
                    'E', Color.web("#ffd54f"), 'W', Color.web("#ffffff"),
                    'P', Color.web("#37474f"), 'O', Color.web("#1a1420"));
            case "zombie" -> colors(
                    'G', Color.web("#7cb342"), 'D', Color.web("#33691e"),
                    'B', Color.web("#6d4c41"), 'A', Color.web("#8d6e63"),
                    'E', Color.web("#ff5252"), 'W', Color.web("#dce775"),
                    'P', Color.web("#3e2723"), 'O', Color.web("#1a1420"));
            case "wraith" -> colors(
                    'G', Color.web("#7e57c2"), 'D', Color.web("#4527a0"),
                    'B', Color.web("#5e35b1"), 'A', Color.web("#9575cd"),
                    'E', Color.web("#80deea"), 'W', Color.web("#b3e5fc"),
                    'P', Color.web("#311b92"), 'O', Color.web("#1a1420"));
            case "hawk" -> colors(
                    'B', Color.web("#8d6e63"), 'A', Color.web("#bcaaa4"),
                    'E', Color.web("#ffeb3b"), 'W', Color.web("#ffffff"),
                    'P', Color.web("#5d4037"), 'O', Color.web("#1a1420"));
            case "mimic" -> colors(
                    'W', Color.web("#8d5524"), 'A', Color.web("#f5c451"),
                    'E', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            default -> colors(
                    'G', Color.web("#4caf50"), 'D', Color.web("#2e7d32"),
                    'E', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
        };
    }

    private static Map<Character, Color> itemPalette(String key) {
        return switch (key) {
            case "ether" -> colors(
                    'B', Color.web("#42a5f5"), 'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case "elixir" -> colors(
                    'R', Color.web("#d32f2f"), 'B', Color.web("#7c4dff"),
                    'A', Color.web("#f5c451"), 'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
            case "weapon", "bow", "dagger" -> colors(
                    'M', Color.web("#e8eef7"), 'W', Color.web("#8d5524"), 'O', Color.web("#1a1420"));
            case "staff" -> colors(
                    'A', Color.web("#ff9800"), 'W', Color.web("#8d5524"), 'O', Color.web("#1a1420"));
            case "armor", "plate" -> colors(
                    'B', Color.web("#90a4ae"), 'M', Color.web("#e8eef7"),
                    'A', Color.web("#546e7a"), 'O', Color.web("#1a1420"));
            case "robe" -> colors(
                    'A', Color.web("#7c4dff"), 'O', Color.web("#1a1420"));
            case "chain" -> colors(
                    'M', Color.web("#cfd8e3"), 'O', Color.web("#1a1420"));
            case "cloak" -> colors(
                    'P', Color.web("#37474f"), 'A', Color.web("#607d8b"), 'O', Color.web("#1a1420"));
            default -> colors(
                    'R', Color.web("#d32f2f"), 'W', Color.web("#ffffff"), 'O', Color.web("#1a1420"));
        };
    }

    private static Map<Character, Color> boltPalette(Color core) {
        return colors('O', Color.web("#1a1420"), 'B', core, 'W', Color.web("#ffffff"));
    }

    private static Map<Character, Color> colors(Object... pairs) {
        Map<Character, Color> result = new HashMap<>();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            result.put((Character) pairs[i], (Color) pairs[i + 1]);
        }
        return result;
    }

    private static String[] rows(String... rows) {
        return rows;
    }
}
