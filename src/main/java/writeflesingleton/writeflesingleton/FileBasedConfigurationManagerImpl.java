package writeflesingleton.writeflesingleton;


public class FileBasedConfigurationManagerImpl extends FileBasedConfigurationManager {

    private static FileBasedConfigurationManager instance;
    private FileBasedConfigurationManagerImpl(){
        super();
    }

    @Override
    public String getConfiguration(String key) {
        return properties.getProperty(key);
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'getConfiguration'");
    }

    @Override
    public <T> T getConfiguration(String key, Class<T> type) {
        String value= properties.getProperty(key);
        if(value!=null){
            return this.convert(value,type);
        }
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'getConfiguration'");
        return null;
    }

    @Override
    public void setConfiguration(String key, String value) {
        properties.setProperty(key,value);
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'setConfiguration'");
    }

    @Override
    public <T> void setConfiguration(String key, T value) {
        properties.setProperty(key,value.toString());
    }

    @Override
    public void removeConfiguration(String key) {
        properties.remove(key);
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'removeConfiguration'");
    }

    @Override
    public void clear() {
        properties.clear();
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'clear'");
    }

    public static FileBasedConfigurationManager getInstance() {
        if(instance==null){
            synchronized (FileBasedConfigurationManagerImpl.class){
                if(instance==null){
                    instance=new FileBasedConfigurationManagerImpl();
                }
            }
        }
        // TODO Auto-generated method stub
        return instance;
    }

    public static void resetInstance() {
        instance=null;
        // TODO Auto-generated method stub
    }
}