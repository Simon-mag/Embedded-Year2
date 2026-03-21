library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;

entity tenta_rtl_20200327 is
    generic(
        g_clock_period  : integer range 10 to 100      := 20;
        g_data_speed    : integer range 9600 to 115200 := 115200 
    );
    Port ( 
        clk                     : in  std_logic;
        reset                   : in  std_logic;
        
        tx_byte_data            : in  std_logic_vector(7 downto 0);
        tx_byte_data_valid      : in  std_logic;
        
        serial_tx               : out std_logic;
        tx_byte_data_ready      : out std_logic);
        
end tenta_rtl_20200327;

architecture rtl of tenta_rtl_20200327 is
    constant c_bit_counter  : natural   := (10**9) / (g_clock_period * g_data_speed) - 1;
    constant c_start_bit    : std_logic := '0';
    constant c_stopp_bit    : std_logic := '1';
    
    type t_state is (s_ready, s_transmit);
    signal state : t_state := s_ready;
    
    signal ix_counter            : integer range 0 to 9;
    signal collected_data_plus   : std_logic_vector(9 downto 0);

    
    signal counter               : natural range 0 to c_bit_counter;
    signal send_bit              : std_logic;
    
begin

    
    p_main : process(clk, reset)
    
    begin
        if rising_edge(clk) then
        
            tx_byte_data_ready <= '0';
            
            case state is 
            
                when s_ready =>
                    serial_tx <= '1';
                    tx_byte_data_ready <= '1';
            
                    if tx_byte_data_valid = '1' then
                        collected_data_plus       <= (c_stopp_bit & tx_byte_data & c_start_bit);
                        counter        <= 0;
                        state          <= s_transmit;
                    end if;
                    
                when s_transmit =>
                    tx_byte_data_ready        <= '0';
                    
                    if send_bit = '1' then
                        serial_tx       <= collected_data_plus(ix_counter);
                        ix_counter      <= ix_counter + 1;
                        
                        if ix_counter = 9 then
                            state           <= s_ready;
                        end if;
                    end if;
                    
            end case;
            
        end if;
        
        if reset = '1' then
            state               <= s_ready;
            tx_byte_data_ready  <= '0';
            serial_tx           <= '1';
            ix_counter          <=  0;
        end if;
    end process p_main;
    
    
    p_counter : process(clk)
    begin
        if rising_edge(clk) then
            if counter < c_bit_counter then
                counter     <= counter + 1;
                send_bit    <= '0'; 
            else
                counter     <=  0;
                send_bit    <= '1';
            end if;
        end if;
        
    end process p_counter;

end rtl;
