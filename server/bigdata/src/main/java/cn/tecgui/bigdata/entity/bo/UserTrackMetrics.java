package cn.tecgui.bigdata.entity.bo;

import lombok.Data;

/**
 * Simplified metrics extracted from web trace events.
 */
@Data
public class UserTrackMetrics {
    private long pvCount;
    private long clickCount;
    private long errorCount;
    private long dwellCount;
    private long lastEventTime;
    private String lastPageUrl;

    public void merge(UserTrackMetrics another) {
        if (another == null) {
            return;
        }
        this.pvCount += another.pvCount;
        this.clickCount += another.clickCount;
        this.errorCount += another.errorCount;
        this.dwellCount += another.dwellCount;
        if (another.lastEventTime > this.lastEventTime) {
            this.lastEventTime = another.lastEventTime;
        }
        if (another.lastPageUrl != null && !another.lastPageUrl.isEmpty()) {
            this.lastPageUrl = another.lastPageUrl;
        }
    }
}

