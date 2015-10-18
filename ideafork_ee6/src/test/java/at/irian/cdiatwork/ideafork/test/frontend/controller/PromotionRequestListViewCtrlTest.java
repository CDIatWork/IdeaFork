package at.irian.cdiatwork.ideafork.test.frontend.controller;

import at.irian.cdiatwork.ideafork.ee.frontend.jsf.view.config.Pages;
import at.irian.cdiatwork.ideafork.ee.frontend.jsf.view.controller.promotion.PromotionRequestListViewCtrl;
import org.apache.deltaspike.core.api.scope.ConversationGroup;
import org.apache.deltaspike.core.spi.scope.window.WindowContext;
import org.apache.deltaspike.testcontrol.api.junit.CdiTestRunner;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import javax.inject.Inject;

@RunWith(CdiTestRunner.class)
public class PromotionRequestListViewCtrlTest {
    @Inject
    private WindowContext windowContext;

    @Inject
    @ConversationGroup(Pages.PromotionSelectionArea.class)
    private PromotionRequestListViewCtrl promotionRequestListViewCtrl;

    @Before
    public void initTestWindow() {
        windowContext.activateWindow("testWindow");
    }

    @Test
    public void searchHintWithoutElExpression() {
        promotionRequestListViewCtrl.setSearchHint("Page");
        Assert.assertEquals(Pages.PromotionSelectionArea.ListPromotions.class, promotionRequestListViewCtrl.applyFilter());
    }

    @Test(expected = IllegalStateException.class)
    public void searchHintWithDeferredElExpression() {
        promotionRequestListViewCtrl.setSearchHint("#{1 + 1}");
        promotionRequestListViewCtrl.applyFilter();
    }

    @Test(expected = IllegalStateException.class)
    public void searchHintWithImmediateElExpression() {
        promotionRequestListViewCtrl.setSearchHint("${1 + 1}");
        promotionRequestListViewCtrl.applyFilter();
    }
}
