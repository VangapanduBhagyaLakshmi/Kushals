package objectRepository;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
      //For First Test case 
      //searchbar in homepage
	@FindBy(name = "q")
	private WebElement SearchBar;
	
	public WebElement getSearchBar() {
		return SearchBar;
	}
	//click on Zircon Necklace in categories
		@FindBy(xpath="//span[text()='Zircon Necklace']")
	    private WebElement zirconNecklaceLink;
		
		
		public WebElement getZirconNecklaceLink() {
			return zirconNecklaceLink;
		}
	//Click product
		@FindBy(xpath="//div[contains(text(),'Zircon Necklace 178383')]")
		private WebElement necklaceProduct;
		public WebElement getNecklaceProduct() {
			return necklaceProduct;
		}
		
		//Incresaing quantity
		@FindBy(xpath="//a[@data-quantity='up']//*[name()='svg']")
		private WebElement increaseProduct;
		
		public WebElement getIncreaseProduct() {
			return increaseProduct;
		}


		
		
		
		
		
	   //for second Test Case	
	    //mouse hover on bangles module and select antique
	    @FindBy(linkText ="Bangles")
         private WebElement banglesMenu;
	
	   @FindBy(linkText = "Antique")
       private WebElement antiqueOption;

	   public WebElement getBanglesMenu() {
		return banglesMenu;
	   }

	   public WebElement getAntiqueOption() {
	  	return antiqueOption;
	   }
	
	     public void hoverAndClickAntique() {
	        Actions actions = new Actions(driver);
	        actions.moveToElement(banglesMenu).perform();
	        antiqueOption.click();
	    }
	     
	 //click on first antiquebangle
	 @FindBy(xpath = "//div[contains(text(),'Antique Bangle 161443')]")
		private WebElement FirstAntiqueBangle;

	 public WebElement getFirstAntiqueBangle() {
			return FirstAntiqueBangle;
		}
	 
		//click on wishlisticon
		@FindBy(xpath  ="//img[contains(@class,'wish_uncheck wishlist_blank_icon')]")
		private WebElement WishlistIcon;

		public WebElement getWishlistIcon() {
			return WishlistIcon;
		}	
	//click the mainwishlisticon after addinng product to wishlist
		@FindBy(xpath = "//img[@class='cart-link__icon']")
		private WebElement MainWishListIcon;
		
		public WebElement getMainWishListIcon() {
			return MainWishListIcon;
		}
		
		//for assertion
		
		@FindBy(xpath = "//div[text()='FestiveCollection']")
		private WebElement productinWishlist;
		
		public WebElement getProductinWishlist() {
			return productinWishlist;
		}
		
		//click 3dots
		@FindBy(xpath = "//div[@data-collection-name='FestiveCollection']/..//*[name()='svg']")
		private WebElement ClickThreeDots;
		
		@FindBy(xpath = "//span[text()='Delete']")
		private WebElement ClickDeleteicon;
		
		
		@FindBy(xpath = "//button[text()='Delete']")
		private WebElement ClickDeleteButton;
		
		
		public WebElement getClickThreeDots() {
			return ClickThreeDots;
		}

		public WebElement getClickDeleteicon() {
			return ClickDeleteicon;
		}

		public WebElement getClickDeleteButton() {
			return ClickDeleteButton;
		}
		
		
		
		
		//For Third Test Case
		//click on earrings module
		@FindBy(linkText = "Earrings")
		private WebElement ClickEarringsModule;

		public WebElement getClickEarringsModule() {
			return ClickEarringsModule;
		}
		 
		//click on firstearring product
		@FindBy(xpath="//div[contains(text(),'188895')]")
		private WebElement ClickFirstEarring;

		public WebElement getClickFirstEarring() {
			return ClickFirstEarring;
		}
		
		//click on AddtoBag
		@FindBy(xpath = "//button[contains(@class,'--large btn-with-cart')]")
		private WebElement AddToBagButton;

		public WebElement getAddToBagButton() {
			return AddToBagButton;
		}
		
		

		//for fourth test case
		//Adding product to cart and move to wishlist

	    @FindBy(partialLinkText = "92.5 Silver")
	    private WebElement ClickSilverModule;
	    public WebElement getClickSilverModule() {
	        return ClickSilverModule;
	    }

	    @FindBy(xpath="(//a[contains(@class,'ctreview-box_link')])[1]")
	    private WebElement ClickDesiCoreimg;
	    public WebElement getClickDesiCoreimg() {
	        return ClickDesiCoreimg;
	    }
	    
	    public void clickOnSilverModule() {
	        ClickSilverModule.click();
	    }

	    public void scrollAndClickDesiCore() {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].scrollIntoView(true);", ClickDesiCoreimg);
	        ClickDesiCoreimg.click();
	    }
	    

	    @FindBy(xpath = "(//span[text()='Kada'])[1]")
	    private WebElement ClickKadaLink;
	    public WebElement getClickKadaLink() {
	        return ClickKadaLink;
	    }

	    @FindBy(xpath="//div[contains(text(),'Silver Kada 135727')]")
	    private WebElement ClickProduct;
	    public WebElement getClickProduct() {
	        return ClickProduct;
	    }
	    
	  
		@FindBy(xpath="//button[contains(@class,'--large btn-with-cart')]")
	    private WebElement ClickAddToBagButton;
	    public WebElement getClickAddToBagButton() {
	        return ClickAddToBagButton;
	    }

	    // Corrected Wishlist Icon (SVG)
	    @FindBy(xpath = "(//*[name()='svg' and contains(@class,'wishlist')])[1]")
	    private WebElement MainWishListIcon1;
	    public WebElement getMainWishListIcon1() {
	        return MainWishListIcon;
	    }

	    // Locator for Wishlist Product (verify added product)
	    @FindBy(xpath = "//div[text()='Silver Kada']"
	    		+ "")
	    private WebElement WishlistProduct;
	    public WebElement getWishlistProduct() {
	        return WishlistProduct;
	    }
	
		//for fifth Test Case
		//Move to payment
		@FindBy(partialLinkText = "Bangles")
		private WebElement BanglesModule;
		
		@FindBy(xpath = "//div[contains(text(),'188759')]")
		private WebElement ClickBangleProduct;
		
		
		@FindBy(xpath = "(//span[text()='*2-6'])[2]")
		private WebElement ClickOnsize;
		
		
		@FindBy(xpath = "//button[contains(@class,'--large btn-with-cart')]")
		private WebElement AddtoBagButton;
		

		public WebElement getBanglesModule() {
			return BanglesModule;
		}

		public WebElement getClickBangleProduct() {
			return ClickBangleProduct;
		}

		public WebElement getAddtoBagButton() {
			return AddtoBagButton;
		}

		public WebElement getClickOnsize() {
			return ClickOnsize;
		}
		
		
	   @FindBy(xpath = "(//*[name()='path'])[27]")
	   private WebElement profileIcon;
	
	   public WebElement getProfileIcon() {
		return profileIcon;
	   }
	
	
		
	   @FindBy(partialLinkText = "Wedding Store")
       private WebElement weddingMenu;
	
	   @FindBy(linkText = "Maang Tikka")
     private WebElement maangTikkaOption;

	
	     public WebElement getWeddingMenu() {
		return weddingMenu;
	}

	   public WebElement getMaangTikkaOption() {
		   return maangTikkaOption;
	   }

		 public void hoverAndClickMaangTikka() {
	        Actions actions = new Actions(driver);
	        actions.moveToElement(weddingMenu).perform();
	        maangTikkaOption.click();
	    }
	     
	     
		@FindBy(xpath = "//div[contains(text(),'Kundan Tikka 187775')]")
		private WebElement clickFirstMaangTikka;
		public WebElement getClickFirstMaangTikka() {
			return clickFirstMaangTikka;
		}
		
		
}
