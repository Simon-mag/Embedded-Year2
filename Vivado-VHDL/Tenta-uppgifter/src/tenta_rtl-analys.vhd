library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;


entity Tenta_uppgift is
Port (
    clk     : in  std_logic;
    reset_n : in  std_logic;

    in_a    : in  std_logic;
    in_b    : in  std_logic;
    in_c    : in  std_logic;
    
    vector_a : in  std_logic_vector(7 downto 0);    
    vector_b : in  std_logic_vector(7 downto 0);
    pass_in  : in  std_logic;

    pass_out   : out std_logic;
    vector_out : out std_logic_vector(7 downto 0);
    logic_out  : out std_logic);
end Tenta_uppgift;

architecture rtl of Tenta_uppgift is
    
    signal in_a_r : std_logic;
    signal in_b_r : std_logic;
    signal logic_int : std_logic;
    
begin

    pass_out <= pass_in;
    
    p_main : process(clk)
    begin
        if rising_edge(clk) then
            in_a_r <= in_a;
            in_b_r <= in_b;

            logic_int <= in_a_r or in_b_r;

            vector_out <= vector_a when logic_int = '1' else vector_b;
            logic_out  <= logic_int and in_c;
        end if;

        if reset_n = '0' then
            vector_out <= (others => '0');
        end if;
    end process p_main;

end rtl;
