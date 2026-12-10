package git.artdeell.mojo.modding.optifine;

import git.artdeell.mojo.Tools;
import git.artdeell.mojo.instances.InstanceInstaller;
import git.artdeell.mojo.utils.DownloadUtils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class OptiFineUtils {

    public static OptiFineVersions downloadOptiFineVersions() throws IOException {
        try {
            return DownloadUtils.downloadStringCached("https://optifine.net/downloads",
                    "of_downloads_page", new OptiFineScraper());
        }catch (DownloadUtils.ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Pixelmon Storm only exposes the known OptiFine HD U G8 build for Minecraft 1.16.5.
     * This is a version pin, not a guarantee that every Pixelmon mod or device is compatible.
     */
    public static OptiFineVersions filterPixelmonStormVersion(OptiFineVersions source) {
        if (source == null || source.gameVersions == null || source.optifineVersions == null) return null;
        OptiFineVersions filtered = new OptiFineVersions();
        filtered.gameVersions = new java.util.ArrayList<>();
        filtered.optifineVersions = new java.util.ArrayList<>();
        for (int i = 0; i < source.gameVersions.size() && i < source.optifineVersions.size(); i++) {
            String gameVersion = source.gameVersions.get(i);
            if (gameVersion == null || !gameVersion.contains("1.16.5")) continue;
            java.util.List<OptiFineVersion> matches = new java.util.ArrayList<>();
            List<OptiFineVersion> versions = source.optifineVersions.get(i);
            if (versions == null) continue;
            for (OptiFineVersion version : versions) {
                if (version != null && version.versionName != null
                        && version.versionName.toUpperCase(java.util.Locale.ROOT).contains("HD U G8")
                        && version.downloadUrl != null && version.downloadUrl.startsWith("https://")) {
                    matches.add(version);
                }
            }
            if (!matches.isEmpty()) {
                filtered.gameVersions.add(gameVersion);
                filtered.optifineVersions.add(matches);
            }
        }
        return filtered.gameVersions.isEmpty() ? null : filtered;
    }

    public static boolean isPixelmonStormTarget(OptiFineVersion version) {
        return version != null && version.gameVersion != null && version.gameVersion.contains("1.16.5")
                && version.versionName != null
                && version.versionName.toUpperCase(java.util.Locale.ROOT).contains("HD U G8")
                && version.downloadUrl != null && version.downloadUrl.startsWith("https://");
    }

    public static InstanceInstaller createInstaller(OptiFineVersion version) {
        if (!isPixelmonStormTarget(version)) {
            throw new IllegalArgumentException("Pixelmon Storm aceita somente OptiFine HD U G8 para Minecraft 1.16.5.");
        }
        int installerHash = Objects.hash(version.versionName, version.gameVersion);
        File installerLocation = new File(Tools.DIR_CACHE, "optifine-installer-"+installerHash+".jar");
        InstanceInstaller instanceInstaller = new InstanceInstaller();
        instanceInstaller.installerUrlTransformer = "optifine";
        instanceInstaller.installerDownloadUrl = version.downloadUrl;
        instanceInstaller.installerJar = installerLocation.getAbsolutePath();
        instanceInstaller.commandLineArgs = List.of("-javaagent:"+ Tools.DIR_DATA+"/forge_installer/forge_installer.jar=OF");
        return instanceInstaller;
    }

    public static class OptiFineVersions {
        public List<String> gameVersions;
        public List<List<OptiFineVersion>> optifineVersions;
    }
    public static class OptiFineVersion {
        public String gameVersion;
        public String versionName;
        public String downloadUrl;
    }
}
