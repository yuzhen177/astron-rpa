package com.iflytek.rpa.market.service.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.iflytek.rpa.market.dao.AppMarketDao;
import com.iflytek.rpa.market.dao.AppMarketResourceDao;
import com.iflytek.rpa.market.dao.AppMarketUserDao;
import com.iflytek.rpa.market.dao.AppMarketVersionDao;
import com.iflytek.rpa.market.entity.AppMarket;
import com.iflytek.rpa.utils.response.AppResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AppMarketServiceImplTest {

    @Mock
    private AppMarketDao appMarketDao;

    @Mock
    private AppMarketUserDao appMarketUserDao;

    @Mock
    private AppMarketResourceDao appMarketResourceDao;

    @Mock
    private AppMarketVersionDao appMarketVersionDao;

    @InjectMocks
    private AppMarketServiceImpl appMarketService;

    @Test
    void dissolveTeamMarketShouldCleanResourcesAndVersions() {
        AppMarket appMarket = new AppMarket();
        appMarket.setMarketId("market-1");
        appMarket.setMarketName("Team Alpha");
        when(appMarketDao.getMarketNameById("market-1")).thenReturn("Team Alpha");

        AppResponse<?> response = appMarketService.dissolveTeamMarket(appMarket);

        assertTrue(response.ok());
        verify(appMarketDao).deleteMarket("market-1");
        verify(appMarketUserDao).deleteAllUser("market-1");
        verify(appMarketResourceDao).deleteResourceByMarketId("market-1");
        verify(appMarketVersionDao).deleteVersionByMarketId("market-1");
    }

    @Test
    void dissolveTeamMarketShouldNotDeleteWhenNameMismatched() {
        AppMarket appMarket = new AppMarket();
        appMarket.setMarketId("market-1");
        appMarket.setMarketName("Wrong Name");
        when(appMarketDao.getMarketNameById("market-1")).thenReturn("Team Alpha");

        AppResponse<?> response = appMarketService.dissolveTeamMarket(appMarket);

        assertFalse(response.ok());
        verify(appMarketDao, never()).deleteMarket("market-1");
        verify(appMarketUserDao, never()).deleteAllUser("market-1");
        verify(appMarketResourceDao, never()).deleteResourceByMarketId("market-1");
        verify(appMarketVersionDao, never()).deleteVersionByMarketId("market-1");
    }
}
