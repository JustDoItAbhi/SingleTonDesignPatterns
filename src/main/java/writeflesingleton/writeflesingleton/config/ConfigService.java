package writeflesingleton.writeflesingleton.config;


import org.springframework.stereotype.Service;
import writeflesingleton.writeflesingleton.FileBasedConfigurationManager;
import writeflesingleton.writeflesingleton.FileBasedConfigurationManagerImpl;

@Service
public class ConfigService {

    private final FileBasedConfigurationManager configManager;

    public ConfigService() {
        this.configManager = FileBasedConfigurationManagerImpl.getInstance();
    }

    public void loadFile(String path) {
        configManager.load(path);
    }

    public String getValue(String key) {
        return configManager.getConfiguration(key);
    }

    public void setValue(String key, String value) {
        configManager.setConfiguration(key, value);
    }

    public void deleteKey(String key) {
        configManager.removeConfiguration(key);
    }

    public void clearAll() {
        configManager.clear();
    }
}
