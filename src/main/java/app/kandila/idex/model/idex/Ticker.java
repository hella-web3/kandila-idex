package app.kandila.idex.model.idex;

/*
{
    "type": "tickers",
    "data": {
        "m": "ETH-USDC",
        "t": 1590408000000,
        "o": "202.11928302",
        "h": "207.58100029",
        "l": "201.85600392",
        "c": "206.00192301",
        "Q": "9.50000000",
        "v": "11297.01959248",
        "q": "2327207.76033252",
        "P": "1.92",
        "n": 14201,
        "a": "206.00207150",
        "b": "206.00084721",
        "u": 848728
    }
}

m	market	string	Market symbol
t	time	integer	Timestamp when the statistics were computed, the opening time of the period is 24 hours prior
o	open	string	Price of the first trade in the period in quote terms
h	high	string	Highest traded price in the period in quote terms
l	low	string	Lowest traded price in the period in quote terms
c	close	string	Price of the last trade in the period in quote terms
Q	closeQuantity	string	Quantity of the last trade in th period in base terms
v	baseVolume	string	Trailing 24-hour trading volume in base terms
q	quoteVolume	string	Trailing 24-hour trading volume in quote terms
P	percentChange	string	Percentage change from open price to close price
n	numTrades	integer	Number of trades in the period
a	ask	string	Best ask price on the order book in quote terms
b	bid	string	Best bid price on the order book in quote terms
u	sequence	integer	Fill sequence number of the last trade in the period
 */

public class Ticker {

        private String type;

        private Data data;

        public String getType() {
                return type;
        }

        public Ticker setType(String type) {
                this.type = type;
                return this;
        }

        public Data getData() {
                return data;
        }

        public Ticker setData(Data data) {
                this.data = data;
                return this;
        }

        @Override
        public String toString() {
                return "Ticker{" +
                        "type='" + type + '\'' +
                        ", data=" + data +
                        '}';
        }
}
