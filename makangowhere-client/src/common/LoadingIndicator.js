import React from 'react';
import { Spin, Icon } from 'antd';

const LoadingIndicator = () => {
    const loadingIcon = <Icon type="loading-3-quarters" style={{ fontSize: 30 }} spin />;
    return (
        <Spin data-testid="loadingIndicator" indicator={loadingIcon} style={{ display: 'block', textAlign: 'center', marginTop: 30 }} />
    );
};

export default LoadingIndicator;