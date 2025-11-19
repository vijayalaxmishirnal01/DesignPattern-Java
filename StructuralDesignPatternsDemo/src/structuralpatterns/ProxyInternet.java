package structuralpatterns;

import java.util.Arrays;
import java.util.List;

public class ProxyInternet implements Internet {

    private Internet realInternet = new RealInternet();

    private static List<String> blockedSites = Arrays.asList(
            "facebook.com", "tiktok.com", "banned.com"
    );

    @Override
    public void connectTo(String site) throws Exception {

        if (blockedSites.contains(site.toLowerCase())) {
            throw new Exception("Access Denied to " + site);
        }

        realInternet.connectTo(site);
    }
}
