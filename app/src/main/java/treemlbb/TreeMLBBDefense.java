package treemlbb;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TreeMLBBDefense {

    static class ItemNode {
        String name;
        String note;
        List<ItemNode> children;

        ItemNode(String name, String note) {
            this.name = name;
            this.note = note;
            this.children = new ArrayList<>();
        }

        void addChild(ItemNode child) {
            children.add(child);
        }
    }

    static void printTree(ItemNode node, int level) {
        if (node == null) return;
        String indent = "  ".repeat(level);
        System.out.println(indent + "+ " + node.name + " (" + node.note + ")");
        for (ItemNode child : node.children) {
            printTree(child, level + 1);
        }
    }

    static void printAllBuildPaths(ItemNode node, List<String> path) {
        if (node == null) return;
        path.add(node.name);
        if (node.children.isEmpty()) {
            System.out.println(String.join(" -> ", path));
        } else {
            for (ItemNode child : node.children) {
                printAllBuildPaths(child, path);
            }
        }
        path.remove(path.size() - 1);
    }

    static int countNodes(ItemNode node) {
        if (node == null) return 0;
        int total = 1;
        for (ItemNode child : node.children) {
            total += countNodes(child);
        }
        return total;
    }

    static int countLeaves(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int total = 0;
        for (ItemNode child : node.children) {
            total += countLeaves(child);
        }
        return total;
    }

    static int height(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int maxChildHeight = 0;
        for (ItemNode child : node.children) {
            maxChildHeight = Math.max(maxChildHeight, height(child));
        }
        return 1 + maxChildHeight;
    }

    static boolean findPath(ItemNode node, String target, List<String> path) {
        if (node == null) return false;
        path.add(node.name);
        if (node.name.equalsIgnoreCase(target)) {
            return true;
        }
        for (ItemNode child : node.children) {
            if (findPath(child, target, path)) {
                return true;
            }
        }
        path.remove(path.size() - 1);
        return false;
    }

    static int countItemOccurrences(ItemNode node, String targetName) {
        if (node == null) return 0;
        int count = 0;
        if (node.name.equalsIgnoreCase(targetName)) {
            count = 1;
        }
        for (ItemNode child : node.children) {
            count += countItemOccurrences(child, targetName);
        }
        return count;
    }

    static void printPathsEndingWith(ItemNode node, List<String> path, String targetLeaf) {
        if (node == null) return;
        path.add(node.name); 
        if (node.children.isEmpty()) {
            if (node.name.equalsIgnoreCase(targetLeaf)) {
                System.out.println(String.join(" -> ", path));
            }
        } else {
            for (ItemNode child : node.children) {
                printPathsEndingWith(child, path, targetLeaf);
            }
        }
        path.remove(path.size() - 1);
    }

    static ItemNode buildAllItems() {

        ItemNode vitalityCrystal  = new ItemNode("Vitality Crystal", "HP");
        ItemNode leatherJerkin    = new ItemNode("Leather Jerkin", "Physical Def");
        ItemNode magicResistCloak = new ItemNode("Magic Resist Cloak", "Magic Def");
        ItemNode healingNecklace  = new ItemNode("Healing Necklace", "HP Regen");
        ItemNode herosRing        = new ItemNode("Hero's Ring", "CD Reduction");

        ItemNode aresBelt = new ItemNode("Ares Belt", "HP");
        aresBelt.addChild(vitalityCrystal);

        ItemNode dreadnaughtArmor = new ItemNode("Dreadnaught Armor", "Physical Def");
        dreadnaughtArmor.addChild(leatherJerkin);
        dreadnaughtArmor.addChild(leatherJerkin);

        ItemNode silenceRobe = new ItemNode("Silence Robe", "Magic Def");
        silenceRobe.addChild(magicResistCloak);
        silenceRobe.addChild(vitalityCrystal);

        ItemNode blackIceShield = new ItemNode("Black Ice Shield", "Physical Def & CD");
        blackIceShield.addChild(leatherJerkin);
        blackIceShield.addChild(herosRing);

        ItemNode steelLegplates = new ItemNode("Steel Legplates", "Physical Def");
        steelLegplates.addChild(leatherJerkin);

        ItemNode moltenEssence = new ItemNode("Molten Essence", "HP & Burning Aura");
        moltenEssence.addChild(vitalityCrystal);

        ItemNode fleetingTime = new ItemNode("Fleeting Time", "CD Reduction");
        fleetingTime.addChild(herosRing);
        fleetingTime.addChild(magicResistCloak);

        ItemNode radiantArmor = new ItemNode("Radiant Armor", "Continuous Magic Def");
        radiantArmor.addChild(silenceRobe);
        radiantArmor.addChild(aresBelt);

        ItemNode chastisePauldron = new ItemNode("Chastise Pauldron", "True Damage Defense");
        chastisePauldron.addChild(aresBelt);
        chastisePauldron.addChild(steelLegplates);

        ItemNode bruteForce = new ItemNode("Brute Force Breastplate", "Movement Speed & Def");
        bruteForce.addChild(aresBelt);
        bruteForce.addChild(leatherJerkin);

        ItemNode immortality = new ItemNode("Immortality", "Resurrection");
        immortality.addChild(aresBelt);
        immortality.addChild(leatherJerkin);

        ItemNode dominanceIce = new ItemNode("Dominance Ice", "Anti-Heal & Atk Speed Reduc");
        dominanceIce.addChild(blackIceShield);
        dominanceIce.addChild(steelLegplates);

        ItemNode athenasShield = new ItemNode("Athena's Shield", "Magic Burst Def");
        athenasShield.addChild(silenceRobe);
        athenasShield.addChild(aresBelt);

        ItemNode oracle = new ItemNode("Oracle", "Heal & Shield Boost");
        oracle.addChild(silenceRobe);
        oracle.addChild(herosRing);

        ItemNode antiqueCuirass = new ItemNode("Antique Cuirass", "Physical Damage Reduc");
        antiqueCuirass.addChild(dreadnaughtArmor);
        antiqueCuirass.addChild(aresBelt);

        ItemNode guardianHelmet = new ItemNode("Guardian Helmet", "Massive HP Regen");
        guardianHelmet.addChild(aresBelt);
        guardianHelmet.addChild(aresBelt);
        guardianHelmet.addChild(healingNecklace);

        ItemNode cursedHelmet = new ItemNode("Cursed Helmet", "Burning Aura Damage");
        cursedHelmet.addChild(moltenEssence);
        cursedHelmet.addChild(magicResistCloak);

        ItemNode thunderBelt = new ItemNode("Thunder Belt", "True Damage Basic Attack");
        thunderBelt.addChild(aresBelt);
        thunderBelt.addChild(leatherJerkin);
        thunderBelt.addChild(magicResistCloak);

        ItemNode queensWings = new ItemNode("Queen's Wings", "Damage Reduc at Low HP");
        queensWings.addChild(aresBelt);
        queensWings.addChild(herosRing);

        ItemNode bladeArmor = new ItemNode("Blade Armor", "Damage Reflection");
        bladeArmor.addChild(steelLegplates);
        bladeArmor.addChild(leatherJerkin);

        ItemNode startBuild = new ItemNode("Start Build", "Root semua item defense");
        startBuild.addChild(fleetingTime);
        startBuild.addChild(radiantArmor);
        startBuild.addChild(chastisePauldron);
        startBuild.addChild(bruteForce);
        startBuild.addChild(immortality);
        startBuild.addChild(dominanceIce);
        startBuild.addChild(athenasShield);
        startBuild.addChild(oracle);
        startBuild.addChild(antiqueCuirass);
        startBuild.addChild(guardianHelmet);
        startBuild.addChild(cursedHelmet);
        startBuild.addChild(thunderBelt);
        startBuild.addChild(queensWings);
        startBuild.addChild(bladeArmor);

        return startBuild;
    }

    static ItemNode findNodeByName(ItemNode root, String name) {
        if (root == null) return null;
        if (root.name.equalsIgnoreCase(name)) return root;
        for (ItemNode child : root.children) {
            ItemNode result = findNodeByName(child, name);
            if (result != null) return result;
        }
        return null;
    }

    static void printItemList(ItemNode startBuild) {
        System.out.println("Daftar item defense yang tersedia:");
        for (int i = 0; i < startBuild.children.size(); i++) {
            ItemNode item = startBuild.children.get(i);
            System.out.println("  [" + (i + 1) + "] " + item.name + " - " + item.note);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Root tunggal seluruh tree
        ItemNode startBuild = buildAllItems();

        System.out.println("MLBB DEFENSE ITEM TREE ANALYZER");
        System.out.println("Root: " + startBuild.name + "\n");

        printItemList(startBuild);

        System.out.println("\nStatistik Keseluruhan Tree: ");
        System.out.println("Total Node  : " + countNodes(startBuild));
        System.out.println("Total Leaves: " + countLeaves(startBuild));
        System.out.println("Tinggi Tree : " + height(startBuild));

        System.out.print("\nMasukkan nama item yang ingin dianalisis: ");
        String inputNama = scanner.nextLine().trim();

        ItemNode selected = findNodeByName(startBuild, inputNama);

        if (selected == null) {
            System.out.println("\nItem \"" + inputNama + "\" tidak ditemukan.");
            System.out.println("Pastikan nama item sesuai dengan daftar di atas.");
            scanner.close();
            return;
        }

        System.out.println("\nHasil Analisis: " + selected.name.toUpperCase());

        System.out.println("\nResep Tree: ");
        printTree(selected, 0);

        System.out.println("\nJalur Build: ");
        printAllBuildPaths(selected, new ArrayList<>());

        System.out.println("\nStatistik Saat Ini");
        System.out.println("Total Node (semua komponen)      : " + countNodes(selected));
        System.out.println("Total Leaves (item dasar)        : " + countLeaves(selected));
        System.out.println("Tinggi Tree (tahap crafting)     : " + height(selected));

        System.out.print("\nCari komponen dalam resep (kosongkan untuk skip): ");
        String cari = scanner.nextLine().trim();

        if (!cari.isEmpty()) {
            List<String> searchPath = new ArrayList<>();
            boolean found = findPath(selected, cari, searchPath);
            if (found) {
                System.out.println("Ditemukan! Path: " + String.join(" -> ", searchPath));
            } else {
                System.out.println("\"" + cari + "\" tidak ditemukan dalam resep " + selected.name + ".");
            }
        }

        System.out.println("\nAnalisis Lanjutan Komponen: ");
        
        System.out.print("Hitung berapa kali item ini muncul dalam resep (misal: 'Ares Belt'): ");
        String itemToCount = scanner.nextLine().trim();
        
        if (!itemToCount.isEmpty()) {
            int occurrences = countItemOccurrences(selected, itemToCount);
            System.out.println("Item \"" + itemToCount + "\" muncul sebanyak: " + occurrences + " kali di dalam " + selected.name);
        }

        System.out.print("\nCari semua jalur menuju material dasar tertentu (misal: 'Vitality Crystal'): ");
        String targetLeaf = scanner.nextLine().trim();

        if (!targetLeaf.isEmpty()) {
            System.out.println("Daftar jalur menuju \"" + targetLeaf + "\" dalam resep " + selected.name + ":");
            printPathsEndingWith(selected, new ArrayList<>(), targetLeaf);
        }

        scanner.close();
    }
}