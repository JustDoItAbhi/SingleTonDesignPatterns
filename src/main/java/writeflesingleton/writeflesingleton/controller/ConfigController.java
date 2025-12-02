package writeflesingleton.writeflesingleton.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import writeflesingleton.writeflesingleton.config.ConfigService;
import writeflesingleton.writeflesingleton.dto.ConfigRequest;
import writeflesingleton.writeflesingleton.dto.UpdateConfigRequest;

@RestController
@RequestMapping("/config")
public class ConfigController {

    @Autowired
    private ConfigService configService;

    // Load properties file
    @PostMapping("/load")
    public String load(@RequestBody ConfigRequest request) {
        configService.loadFile(request.getFilePath());
        return "Configuration loaded.";
    }

    // Get value by key
    @GetMapping("/{key}")
    public String getValue(@PathVariable String key) {
        return configService.getValue(key);
    }

    // Set key-value
    @PostMapping("/set")
    public String setValue(@RequestBody UpdateConfigRequest request) {
        configService.setValue(request.getKey(), request.getValue());
        return "Updated successfully.";
    }

    // Delete key
    @DeleteMapping("/{key}")
    public String delete(@PathVariable String key) {
        configService.deleteKey(key);
        return "Deleted key: " + key;
    }

    // Clear all
    @DeleteMapping("/clear")
    public String clear() {
        configService.clearAll();
        return "All configuration cleared.";
    }
}
