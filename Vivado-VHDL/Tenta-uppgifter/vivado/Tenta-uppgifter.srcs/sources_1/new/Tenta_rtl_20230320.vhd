
library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;

entity Tenta_rtl_20230320 is
    Port (
        clk         : in  std_logic;
        reset_n     : in  std_logic;
        
        toggle_en   : in  std_logic;
        sel_a       : in  std_logic;
        sel_b       : in  std_logic;
        sel_c       : in  std_logic;
        vector_in_a : in  std_logic_vector(7 downto 0);
        vector_in_b : in  std_logic_vector(7 downto 0);
        
        data_out    : out std_logic_vector(7 downto 0);
        toggle_out  : out std_logic);
end Tenta_rtl_20230320;

architecture rtl of Tenta_rtl_20230320 is

signal sel_a_and_b     : std_logic;
signal toggle_en_r     : std_logic;
signal toggle_en_2r    : std_logic;
signal toggle_out_int  : std_logic;
signal sel_comb        : std_logic;

begin
    
    toggle_out <= toggle_out_int;
    
    p_main : process(clk)
    begin
        if rising_edge(clk) then
            toggle_en_r  <= toggle_en;
            toggle_en_2r <= toggle_en_r;
            
            sel_a_and_b    <= (sel_a and sel_b); 
            sel_comb       <=  sel_a_and_b when sel_c = '0' else '0' ;
            --toggle_out_int <= '0' when toggle_en_2r = '0' else (not toggle_out_int);
            
            with toggle_en_2r select
                toggle_out_int <= (not toggle_out_int) when '1',
                                    '0' when others;
                                      
            data_out       <=  vector_in_a when sel_comb = '1' else vector_in_b;
            
            
        end if;
        
        if reset_n = '0' then
            data_out <= (others => '0');
        end if;
    end process p_main;
    

end rtl;
