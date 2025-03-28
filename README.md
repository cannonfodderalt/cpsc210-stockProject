# Stock Simulator

For my CPSC 210 Personal Project, I will be creating a makeshift stock market. 

The user will begin with some arbitrary amount of money, and be able to do the following:
- Buy stock options
- Create new stocks
- Sell stocks

These stocks will fluctuate up and down randomly, some more than others, giving the user different choices as they get taxed every day. The user will not be allowed to go into debt, and the game will end when the user no longer has any value, or quits. While this project has no practical use, I wanted to experiment with larger and smaller values of randomness, as well as to include financial aspects to my coding project, which I've recently been quite interested in. The strategic aspect of a randomized game also intrigues me.


# User Stories

- As a user, I want to be able to view my current value
- As a user, I want to be able to see the different stock options
- As a user, I want to be able to list all the stocks in my portfolio
- As a user, I want to be able to add stocks to my portfolio
- As a user, I want to be able to remove stocks from my portfolio
- As a user, I want to be able to add a new stock to the buy menu
- As a user, when I select the quit option, I want to be reminded to save my portfolio to file and have the option to do so
- As a user, when I start the application, I want to be given the option to load my portfolio from file.

## Phase 4: Task 2

Sample of eventLog prints to console:

Wed Mar 26 00:20:50 PDT 2025
User bought 40 shares of AAPL.
Wed Mar 26 00:20:57 PDT 2025
50 shares of AAPL sold.
Wed Mar 26 00:21:10 PDT 2025
Stock added: Name - BOB, $1000.0, Shares -  50, Volatility - 1.0.

## Phase 4: Task 3

One refactoring change I could make is to the `Portfolio` class. Currently, the hashMap stockList uses `String` and `Integer` as its keys and values. I could instead refactor it to use `Stock` and `Integer`. If I did this, I would be able to access a stock's prices and shares much more easily. In addition, I would not lose any functionality because I would still have access to the stock's name. I could also link it to `StockCatalog`, which would ensure that all of the names of the stocks that exist remain constant throughout, in case of data discrepancies for whatever reason.