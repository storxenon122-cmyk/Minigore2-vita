package android.support.v4.app;

import java.util.List;

public class FragmentManagerNonConfig {
    private final List mChildNonConfigs;
    private final List mFragments;

    FragmentManagerNonConfig(List list, List list2) {
        this.mFragments = list;
        this.mChildNonConfigs = list2;
    }

    List getFragments() {
        return this.mFragments;
    }

    List getChildNonConfigs() {
        return this.mChildNonConfigs;
    }
}
