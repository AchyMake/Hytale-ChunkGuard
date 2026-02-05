package org.achymake.chunkguard.files;

import java.util.ArrayList;
import java.util.HashMap;

public record ChunkGuardConfig(HashMap<String, ArrayList<String>> Whitelisted) {
}