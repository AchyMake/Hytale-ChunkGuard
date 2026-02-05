package org.achymake.chunkguard.handlers;

public class EntityHandler {
    public boolean isLivestock(String entityID) {
        if (entityID != null) {
            if (entityID.equalsIgnoreCase("bison") || entityID.equalsIgnoreCase("bison_calf")) {
                return true;
            } else if (entityID.equalsIgnoreCase("boar") || entityID.equalsIgnoreCase("boar_piglet")) {
                return true;
            } else if (entityID.equalsIgnoreCase("bunny") || entityID.equalsIgnoreCase("rabbit")) {
                return true;
            } else if (entityID.equalsIgnoreCase("camel") || entityID.equalsIgnoreCase("camel_calf")) {
                return true;
            } else if (entityID.equalsIgnoreCase("chicken") || entityID.equalsIgnoreCase("chicken_chick") ||
                    entityID.equalsIgnoreCase("chicken_desert") || entityID.equalsIgnoreCase("chicken_desert_chick")) {
                return true;
            } else if (entityID.equalsIgnoreCase("cow") || entityID.equalsIgnoreCase("cow_calf")) {
                return true;
            } else if (entityID.equalsIgnoreCase("goat") || entityID.equalsIgnoreCase("goat_kid")) {
                return true;
            } else if (entityID.equalsIgnoreCase("horse") || entityID.equalsIgnoreCase("horse_foal") ||
                    entityID.equalsIgnoreCase("horse_skeleton") || entityID.equalsIgnoreCase("horse_skeleton_armored")) {
                return true;
            } else if (entityID.equalsIgnoreCase("mouflon") || entityID.equalsIgnoreCase("mouflon_lamb")) {
                return true;
            } else if (entityID.equalsIgnoreCase("mouse")) {
                return true;
            } else if (entityID.equalsIgnoreCase("pig") || entityID.equalsIgnoreCase("pig_piglet") ||
                    entityID.equalsIgnoreCase("pig_wild") || entityID.equalsIgnoreCase("pig_wild_piglet")) {
                return true;
            } else if (entityID.equalsIgnoreCase("ram") || entityID.equalsIgnoreCase("ram_lamb")) {
                return true;
            } else if (entityID.equalsIgnoreCase("sheep") || entityID.equalsIgnoreCase("sheep_lamb")) {
                return true;
            } else if (entityID.equalsIgnoreCase("skrill") || entityID.equalsIgnoreCase("skrill_chick")) {
                return true;
            } else if (entityID.equalsIgnoreCase("turkey") || entityID.equalsIgnoreCase("turkey_chick")) {
                return true;
            } else return entityID.equalsIgnoreCase("warthog") || entityID.equalsIgnoreCase("warthog_piglet");
        } return false;
    }
}
