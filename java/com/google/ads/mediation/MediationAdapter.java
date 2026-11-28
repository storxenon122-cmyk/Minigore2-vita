package com.google.ads.mediation;

import com.google.ads.mediation.MediationServerParameters;

@Deprecated
public interface MediationAdapter<ADDITIONAL_PARAMETERS, SERVER_PARAMETERS extends MediationServerParameters> {
    void destroy();

    Class getAdditionalParametersType();

    Class getServerParametersType();
}
