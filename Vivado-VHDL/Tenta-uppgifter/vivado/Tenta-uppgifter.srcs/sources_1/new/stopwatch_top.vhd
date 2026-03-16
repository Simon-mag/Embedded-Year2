
library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;

entity stopwatch_top is
Port ( 
    clk_50      : in std_logic;
    reset       : in std_logic;
    
    btn_start_stop_n    : in std_logic;
    btn_reset_n         : in std_logic;
    
    hex0_n              : out std_logic_vector(6 downto 0);
    hex1_n              : out std_logic_vector(6 downto 0);
    hex2_n              : out std_logic_vector(6 downto 0);
    hex3_n              : out std_logic_vector(6 downto 0));
    
end stopwatch_top;

architecture rtl of stopwatch_top is

constant count_max : integer := 50_000 - 1;

type t_state is (s_idle, s_active, s_reset, s_over_limit);
signal state : t_state := s_idle; 

signal clk : std_logic;
signal counter_1ms : natural range 0 to count_max;
signal s_value     : integer range 0 to 1000;
signal ms_value    : integer range 0 to 100;

signal btn_start_stop_n_r  : std_logic;
signal btn_start_stop_n_2r : std_logic;
signal btn_start_stop_n_3r : std_logic;

signal btn_reset_n_r     : std_logic;
signal btn_reset_n_2r    : std_logic;

signal input_vector_s    : std_logic_vector(7 downto 0);
signal input_vector_ms   : std_logic_vector(7 downto 0);
signal valid_input_s     : std_logic;
signal valid_input_ms    : std_logic;
signal valid_output_s    : std_logic;
signal valid_output_ms   : std_logic;

signal bcd_0_s    : std_logic_vector(3 downto 0);
signal bcd_1_s    : std_logic_vector(3 downto 0);
signal bcd_2_s    : std_logic_vector(3 downto 0);
signal bcd_0_ms   : std_logic_vector(3 downto 0);
signal bcd_1_ms   : std_logic_vector(3 downto 0);
signal bcd_2_ms   : std_logic_vector(3 downto 0);

begin
    clk <= clk_50;
    input_vector_s  <= std_logic_vector(to_unsigned(s_value,  input_vector_s'length));
    input_vector_ms <= std_logic_vector(to_unsigned(ms_value, input_vector_ms'length));

    p_main : process(clk, reset)
    begin
        if rising_edge(clk) then
            case state is 
                when s_idle =>
                    if btn_start_stop_n_2r = '0' and btn_start_stop_n_3r = '1' then
                        state <= s_active;
                    end if;              
                    
                when s_active =>
                    if btn_start_stop_n_2r = '0' and btn_start_stop_n_3r = '1' then
                        state <= s_idle;
                    end if;
                    
                when s_reset => 
                    state <= s_idle;
            end case;
        end if;
        
        if reset = '1' or btn_reset_n_2r = '1' then
            state <= s_reset;
        end if;
    end process p_main;


    p_counter : process(clk)
    begin
        if rising_edge(clk) and state = s_active then
            if counter_1ms < count_max then
                counter_1ms <= counter_1ms + 1;
            else 
                counter_1ms <= 0;  
                -- Add time logic --
                if ms_value = 100 then
                    s_value  <= s_value + 1;
                    ms_value <= 0;
                end if;
            end if;
        end if;
        
        if reset = '1' then
            counter_1ms <= 0;
            s_value     <= 0;
            ms_value    <= 0;
        end if;
        
    end process p_counter;
    
    
    p_sync : process(clk) 
    begin
        if rising_edge(clk) then
            btn_start_stop_n_r <= btn_start_stop_n;
            btn_start_stop_n_2r <= btn_start_stop_n_r;
            btn_start_stop_n_3r <= btn_start_stop_n_2r;
            
            btn_reset_n_r <= btn_reset_n;
            btn_reset_n_2r <= btn_reset_n_r;  
        end if;
    end process p_sync;
    
    
    
    -- instance of bcd_rom for seconds --
    i_bcd_decode_rom_s : entity work.bcd_decode_rom(rtl)
    port map(
        clk         => clk,
        reset       => reset,
    
        input_vector   => input_vector_ms,
        valid_in       => valid_input_ms,
        ready          => open,
    
        -- output result
        bcd_0          => bcd_0_s,
        bcd_1          => bcd_1_s,
        bcd_2          => bcd_2_s,
        valid_out      => valid_output_s
    );
    
    -- instance of bcd_rom for milliseconds --
    i_bcd_decode_rom_ms : entity work.bcd_decode_rom(rtl)
    port map(
        clk         => clk,
        reset       => reset,
    
        input_vector   => input_vector_s,
        valid_in       => valid_input_s,
        ready          => open,
    
        -- output result
        bcd_0          => bcd_0_ms,
        bcd_1          => bcd_1_ms,
        bcd_2          => bcd_2_ms,
        valid_out      => valid_output_ms
    );

end rtl;
