package android.support.v4.app;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.support.annotation.RequiresApi;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
@TargetApi(21)
class FragmentTransitionCompat21 {
    FragmentTransitionCompat21() {
    }

    static String access$000(Map x0, String x1) {
        return findKeyForValue(x0, x1);
    }

    public static Object cloneTransition(Object transition) {
        if (transition == null) {
            return null;
        }
        Transition copy = ((Transition) transition).clone();
        return copy;
    }

    public static Object wrapTransitionInSet(Object transition) {
        if (transition == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) transition);
        return transitionSet;
    }

    public static void setSharedElementTargets(Object transitionObj, View nonExistentView, ArrayList arrayList) {
        TransitionSet transition = (TransitionSet) transitionObj;
        List<View> views = transition.getTargets();
        views.clear();
        int count = arrayList.size();
        for (int i = 0; i < count; i++) {
            View view = (View) arrayList.get(i);
            bfsAddViewChildren(views, view);
        }
        views.add(nonExistentView);
        arrayList.add(nonExistentView);
        addTargets(transition, arrayList);
    }

    private static void bfsAddViewChildren(List list, View startView) {
        int startIndex = list.size();
        if (!containedBeforeIndex(list, startView, startIndex)) {
            list.add(startView);
            for (int index = startIndex; index < list.size(); index++) {
                View view = (View) list.get(index);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int childIndex = 0; childIndex < childCount; childIndex++) {
                        View child = viewGroup.getChildAt(childIndex);
                        if (!containedBeforeIndex(list, child, startIndex)) {
                            list.add(child);
                        }
                    }
                }
            }
        }
    }

    private static boolean containedBeforeIndex(List list, View view, int maxIndex) {
        for (int i = 0; i < maxIndex; i++) {
            if (list.get(i) == view) {
                return true;
            }
        }
        return false;
    }

    public static void setEpicenter(Object transitionObj, View view) {
        if (view != null) {
            Transition transition = (Transition) transitionObj;
            Rect epicenter = new Rect();
            getBoundsOnScreen(view, epicenter);
            transition.setEpicenterCallback(new 1(epicenter));
        }
    }

    static class 1 extends Transition.EpicenterCallback {
        final Rect val$epicenter;

        1(Rect rect) {
            this.val$epicenter = rect;
        }

        @Override
        public Rect onGetEpicenter(Transition transition) {
            return this.val$epicenter;
        }
    }

    public static void getBoundsOnScreen(View view, Rect epicenter) {
        int[] loc = new int[2];
        view.getLocationOnScreen(loc);
        epicenter.set(loc[0], loc[1], loc[0] + view.getWidth(), loc[1] + view.getHeight());
    }

    public static void addTargets(Object transitionObj, ArrayList arrayList) {
        Transition transition = (Transition) transitionObj;
        if (transition != null) {
            if (transition instanceof TransitionSet) {
                TransitionSet set = (TransitionSet) transition;
                int numTransitions = set.getTransitionCount();
                for (int i = 0; i < numTransitions; i++) {
                    Transition child = set.getTransitionAt(i);
                    addTargets(child, arrayList);
                }
                return;
            }
            if (!hasSimpleTarget(transition)) {
                List<View> targets = transition.getTargets();
                if (isNullOrEmpty(targets)) {
                    int numViews = arrayList.size();
                    for (int i2 = 0; i2 < numViews; i2++) {
                        transition.addTarget((View) arrayList.get(i2));
                    }
                }
            }
        }
    }

    private static boolean hasSimpleTarget(Transition transition) {
        return (isNullOrEmpty(transition.getTargetIds()) && isNullOrEmpty(transition.getTargetNames()) && isNullOrEmpty(transition.getTargetTypes())) ? false : true;
    }

    private static boolean isNullOrEmpty(List list) {
        return list == null || list.isEmpty();
    }

    public static Object mergeTransitionsTogether(Object transition1, Object transition2, Object transition3) {
        TransitionSet transitionSet = new TransitionSet();
        if (transition1 != null) {
            transitionSet.addTransition((Transition) transition1);
        }
        if (transition2 != null) {
            transitionSet.addTransition((Transition) transition2);
        }
        if (transition3 != null) {
            transitionSet.addTransition((Transition) transition3);
        }
        return transitionSet;
    }

    static class 2 implements Transition.TransitionListener {
        final ArrayList val$exitingViews;
        final View val$fragmentView;

        2(View view, ArrayList arrayList) {
            this.val$fragmentView = view;
            this.val$exitingViews = arrayList;
        }

        @Override
        public void onTransitionStart(Transition transition) {
        }

        @Override
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.val$fragmentView.setVisibility(8);
            int numViews = this.val$exitingViews.size();
            for (int i = 0; i < numViews; i++) {
                ((View) this.val$exitingViews.get(i)).setVisibility(0);
            }
        }

        @Override
        public void onTransitionCancel(Transition transition) {
        }

        @Override
        public void onTransitionPause(Transition transition) {
        }

        @Override
        public void onTransitionResume(Transition transition) {
        }
    }

    public static void scheduleHideFragmentView(Object exitTransitionObj, View fragmentView, ArrayList arrayList) {
        Transition exitTransition = (Transition) exitTransitionObj;
        exitTransition.addListener(new 2(fragmentView, arrayList));
    }

    public static Object mergeTransitionsInSequence(Object exitTransitionObj, Object enterTransitionObj, Object sharedElementTransitionObj) {
        Transition staggered = null;
        Transition exitTransition = (Transition) exitTransitionObj;
        Transition enterTransition = (Transition) enterTransitionObj;
        Transition sharedElementTransition = (Transition) sharedElementTransitionObj;
        if (exitTransition != null && enterTransition != null) {
            staggered = new TransitionSet().addTransition(exitTransition).addTransition(enterTransition).setOrdering(1);
        } else if (exitTransition != null) {
            staggered = exitTransition;
        } else if (enterTransition != null) {
            staggered = enterTransition;
        }
        if (sharedElementTransition == null) {
            return staggered;
        }
        TransitionSet together = new TransitionSet();
        if (staggered != null) {
            together.addTransition(staggered);
        }
        together.addTransition(sharedElementTransition);
        return together;
    }

    public static void beginDelayedTransition(ViewGroup sceneRoot, Object transition) {
        TransitionManager.beginDelayedTransition(sceneRoot, (Transition) transition);
    }

    public static ArrayList prepareSetNameOverridesOptimized(ArrayList arrayList) {
        ArrayList<String> names = new ArrayList<>();
        int numSharedElements = arrayList.size();
        for (int i = 0; i < numSharedElements; i++) {
            View view = (View) arrayList.get(i);
            names.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        return names;
    }

    public static void setNameOverridesOptimized(View sceneRoot, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int numSharedElements = arrayList2.size();
        ArrayList<String> outNames = new ArrayList<>();
        for (int i = 0; i < numSharedElements; i++) {
            View view = (View) arrayList.get(i);
            String name = view.getTransitionName();
            outNames.add(name);
            if (name != null) {
                view.setTransitionName(null);
                String inName = (String) map.get(name);
                for (int j = 0; j < numSharedElements; j++) {
                    if (inName.equals(arrayList3.get(j))) {
                        ((View) arrayList2.get(j)).setTransitionName(name);
                        break;
                    }
                }
            }
        }
        OneShotPreDrawListener.add(sceneRoot, new 3(numSharedElements, arrayList2, arrayList3, arrayList, outNames));
    }

    static class 3 implements Runnable {
        final ArrayList val$inNames;
        final int val$numSharedElements;
        final ArrayList val$outNames;
        final ArrayList val$sharedElementsIn;
        final ArrayList val$sharedElementsOut;

        3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.val$numSharedElements = i;
            this.val$sharedElementsIn = arrayList;
            this.val$inNames = arrayList2;
            this.val$sharedElementsOut = arrayList3;
            this.val$outNames = arrayList4;
        }

        @Override
        public void run() {
            for (int i = 0; i < this.val$numSharedElements; i++) {
                ((View) this.val$sharedElementsIn.get(i)).setTransitionName((String) this.val$inNames.get(i));
                ((View) this.val$sharedElementsOut.get(i)).setTransitionName((String) this.val$outNames.get(i));
            }
        }
    }

    public static void captureTransitioningViews(ArrayList arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.isTransitionGroup()) {
                    arrayList.add(viewGroup);
                    return;
                }
                int count = viewGroup.getChildCount();
                for (int i = 0; i < count; i++) {
                    View child = viewGroup.getChildAt(i);
                    captureTransitioningViews(arrayList, child);
                }
                return;
            }
            arrayList.add(view);
        }
    }

    public static void findNamedViews(Map map, View view) {
        if (view.getVisibility() == 0) {
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                map.put(transitionName, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int count = viewGroup.getChildCount();
                for (int i = 0; i < count; i++) {
                    View child = viewGroup.getChildAt(i);
                    findNamedViews(map, child);
                }
            }
        }
    }

    static class 4 implements Runnable {
        final Map val$nameOverrides;
        final ArrayList val$sharedElementsIn;

        4(ArrayList arrayList, Map map) {
            this.val$sharedElementsIn = arrayList;
            this.val$nameOverrides = map;
        }

        @Override
        public void run() {
            int numSharedElements = this.val$sharedElementsIn.size();
            for (int i = 0; i < numSharedElements; i++) {
                View view = (View) this.val$sharedElementsIn.get(i);
                String name = view.getTransitionName();
                if (name != null) {
                    String inName = FragmentTransitionCompat21.access$000(this.val$nameOverrides, name);
                    view.setTransitionName(inName);
                }
            }
        }
    }

    public static void setNameOverridesUnoptimized(View sceneRoot, ArrayList arrayList, Map map) {
        OneShotPreDrawListener.add(sceneRoot, new 4(arrayList, map));
    }

    private static String findKeyForValue(Map map, String value) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (value.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    static class 5 implements Transition.TransitionListener {
        final Object val$enterTransition;
        final ArrayList val$enteringViews;
        final Object val$exitTransition;
        final ArrayList val$exitingViews;
        final Object val$sharedElementTransition;
        final ArrayList val$sharedElementsIn;

        5(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.val$enterTransition = obj;
            this.val$enteringViews = arrayList;
            this.val$exitTransition = obj2;
            this.val$exitingViews = arrayList2;
            this.val$sharedElementTransition = obj3;
            this.val$sharedElementsIn = arrayList3;
        }

        @Override
        public void onTransitionStart(Transition transition) {
            if (this.val$enterTransition != null) {
                FragmentTransitionCompat21.replaceTargets(this.val$enterTransition, this.val$enteringViews, null);
            }
            if (this.val$exitTransition != null) {
                FragmentTransitionCompat21.replaceTargets(this.val$exitTransition, this.val$exitingViews, null);
            }
            if (this.val$sharedElementTransition != null) {
                FragmentTransitionCompat21.replaceTargets(this.val$sharedElementTransition, this.val$sharedElementsIn, null);
            }
        }

        @Override
        public void onTransitionEnd(Transition transition) {
        }

        @Override
        public void onTransitionCancel(Transition transition) {
        }

        @Override
        public void onTransitionPause(Transition transition) {
        }

        @Override
        public void onTransitionResume(Transition transition) {
        }
    }

    public static void scheduleRemoveTargets(Object overallTransitionObj, Object enterTransition, ArrayList arrayList, Object exitTransition, ArrayList arrayList2, Object sharedElementTransition, ArrayList arrayList3) {
        Transition overallTransition = (Transition) overallTransitionObj;
        overallTransition.addListener(new 5(enterTransition, arrayList, exitTransition, arrayList2, sharedElementTransition, arrayList3));
    }

    public static void swapSharedElementTargets(Object sharedElementTransitionObj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet sharedElementTransition = (TransitionSet) sharedElementTransitionObj;
        if (sharedElementTransition != null) {
            sharedElementTransition.getTargets().clear();
            sharedElementTransition.getTargets().addAll(arrayList2);
            replaceTargets(sharedElementTransition, arrayList, arrayList2);
        }
    }

    public static void replaceTargets(Object transitionObj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) transitionObj;
        if (transition instanceof TransitionSet) {
            TransitionSet set = (TransitionSet) transition;
            int numTransitions = set.getTransitionCount();
            for (int i = 0; i < numTransitions; i++) {
                Transition child = set.getTransitionAt(i);
                replaceTargets(child, arrayList, arrayList2);
            }
            return;
        }
        if (!hasSimpleTarget(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int targetCount = arrayList2 == null ? 0 : arrayList2.size();
            for (int i2 = 0; i2 < targetCount; i2++) {
                transition.addTarget((View) arrayList2.get(i2));
            }
            for (int i3 = arrayList.size() - 1; i3 >= 0; i3--) {
                transition.removeTarget((View) arrayList.get(i3));
            }
        }
    }

    public static void addTarget(Object transitionObj, View view) {
        if (transitionObj != null) {
            Transition transition = (Transition) transitionObj;
            transition.addTarget(view);
        }
    }

    public static void removeTarget(Object transitionObj, View view) {
        if (transitionObj != null) {
            Transition transition = (Transition) transitionObj;
            transition.removeTarget(view);
        }
    }

    public static void setEpicenter(Object transitionObj, Rect epicenter) {
        if (transitionObj != null) {
            Transition transition = (Transition) transitionObj;
            transition.setEpicenterCallback(new 6(epicenter));
        }
    }

    static class 6 extends Transition.EpicenterCallback {
        final Rect val$epicenter;

        6(Rect rect) {
            this.val$epicenter = rect;
        }

        @Override
        public Rect onGetEpicenter(Transition transition) {
            if (this.val$epicenter == null || this.val$epicenter.isEmpty()) {
                return null;
            }
            return this.val$epicenter;
        }
    }

    static class 7 implements Runnable {
        final Map val$nameOverrides;
        final ArrayList val$sharedElementsIn;

        7(ArrayList arrayList, Map map) {
            this.val$sharedElementsIn = arrayList;
            this.val$nameOverrides = map;
        }

        @Override
        public void run() {
            int numSharedElements = this.val$sharedElementsIn.size();
            for (int i = 0; i < numSharedElements; i++) {
                View view = (View) this.val$sharedElementsIn.get(i);
                String name = view.getTransitionName();
                String inName = (String) this.val$nameOverrides.get(name);
                view.setTransitionName(inName);
            }
        }
    }

    public static void scheduleNameReset(ViewGroup sceneRoot, ArrayList arrayList, Map map) {
        OneShotPreDrawListener.add(sceneRoot, new 7(arrayList, map));
    }
}
