package git.artdeell.mojo.modding;

import android.app.Application;
import android.util.Log;

import git.artdeell.mojo.Tools;
import git.artdeell.mojo.modding.forge.ForgelikeUtils;
import git.artdeell.mojo.modding.modpacks.api.modloader.ForgelikeLoaderInstaller;
import git.artdeell.mojo.modding.modpacks.api.modloader.LoaderInstaller;
import git.artdeell.mojo.utils.lifecycle.ContextExecutor;

import java.io.File;
import java.io.IOException;

/** Pixelmon Storm's pinned game profile and per-instance configuration setup. */
public final class PixelmonStormSetup {
    public static final String MINECRAFT_VERSION = "1.16.5";
    public static final String FORGE_VERSION = "36.2.34";
    public static final String PIXELMON_VERSION = "9.1.13";

    private static final String CONFIG_ASSET = "pixelstorm/pixelmon_config.yml";
    private static final String CONFIG_RELATIVE_PATH = "config/pixelmon/config.yml";
    private static final String TAG = "PixelmonStormSetup";

    private PixelmonStormSetup() { }

    /**
     * Creates the same Forge installer used by Mojo, but pins it to the configured
     * Pixelmon Storm target instead of accepting a different loader version.
     * The bundled forge_installer Java agent handles the installer's dialogs
     * inside the launcher's own AWT installation activity.
     */
    public static LoaderInstaller createPinnedForgeInstaller(String minecraftVersion, String forgeVersion) throws IOException {
        if (!MINECRAFT_VERSION.equals(minecraftVersion)) {
            throw new IOException("Pixelmon Storm requer Minecraft " + MINECRAFT_VERSION
                    + "; o modpack informou " + minecraftVersion + ".");
        }
        if (!FORGE_VERSION.equals(forgeVersion)) {
            throw new IOException("Pixelmon Storm requer Forge " + FORGE_VERSION
                    + "; o modpack informou " + forgeVersion + ".");
        }
        Log.i(TAG, "Preparing Forge " + FORGE_VERSION + " for Minecraft " + MINECRAFT_VERSION);
        return new ForgelikeLoaderInstaller(ForgelikeUtils.FORGE_UTILS,
                MINECRAFT_VERSION, FORGE_VERSION);
    }

    /**
     * Copies the supplied Pixelmon config into this instance only. Existing
     * player/modpack configuration is deliberately preserved.
     * @return true when the bundled config was copied; false when one already existed.
     */
    public static boolean applyPixelmonConfig(File instanceDirectory) throws IOException {
        if (instanceDirectory == null) throw new IOException("Diretório da instância não informado.");
        File target = new File(instanceDirectory, CONFIG_RELATIVE_PATH);
        if (target.isFile() && target.length() > 0L) {
            Log.i(TAG, "Existing Pixelmon config preserved: " + target.getAbsolutePath());
            return false;
        }

        Application application = ContextExecutor.getApplication();
        if (application == null) {
            throw new IOException("O contexto do launcher não está disponível para aplicar a configuração Pixelmon.");
        }
        Tools.copyAssetFile(application.getAssets(), CONFIG_ASSET, target, false);
        if (!target.isFile() || target.length() == 0L) {
            throw new IOException("Não foi possível instalar a configuração Pixelmon: " + target.getAbsolutePath());
        }
        Log.i(TAG, "Pixelmon config installed: " + target.getAbsolutePath());
        return true;
    }
}
