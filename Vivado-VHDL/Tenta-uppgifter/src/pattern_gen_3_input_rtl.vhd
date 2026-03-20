library ieee;
   use ieee.std_logic_1164.all;
   use ieee.numeric_std.all;

entity pattern_gen_3_input is
   port(
      clk                     : in  std_logic;
      reset_n                 : in  std_logic;
      -- Control interface
      pattern_a               : in  std_logic;
      pattern_b               : in  std_logic;
      pattern_c               : in  std_logic;
      busy                    : out std_logic;

      -- Output signals
      out_a                   : out std_logic;
      out_b                   : out std_logic;
      out_c                   : out std_logic;
      out_d                   : out std_logic);
end entity pattern_gen_3_input;

-- Continue below...
architecture rtl of pattern_gen_3_input is

   type t_state is (s_waiting, s_print_p);
   signal state : t_state := s_waiting;

   type t_pattern is (pattern_a, pattern_b, pattern_c);
   signal pattern : t_pattern;

   --signal counter : integer 0 to 6;

   constant c_out_a_p_a    : std_logic_vector(6 downto 0)   := "0101010";
   constant c_out_b_p_a    : std_logic_vector(6 downto 0)   := "0101000";
   constant c_out_c_p_a    : std_logic_vector(6 downto 0)   := "0100100";
   constant c_out_d_p_a    : std_logic_vector(6 downto 0)   := "0101100";

   constant c_out_a_p_b    : std_logic_vector(6 downto 0)   := "0111110";
   constant c_out_b_p_b    : std_logic_vector(6 downto 0)   := "0101010";
   constant c_out_c_p_b    : std_logic_vector(6 downto 0)   := "0101100";
   constant c_out_d_p_b    : std_logic_vector(6 downto 0)   := "0110110";

   constant c_out_a_p_c    : std_logic_vector(6 downto 0)   := "0000010";
   constant c_out_b_p_c    : std_logic_vector(6 downto 0)   := "0100000";
   constant c_out_c_p_c    : std_logic_vector(6 downto 0)   := "0011000";
   constant c_out_d_p_c    : std_logic_vector(6 downto 0)   := "0010100";

begin
   

   p_main : process(clk)
   variable counter : integer range 0 to 6;
   begin
      if rising_edge(clk) then
         busy  <= '0';
         out_a <= '0';
         out_b <= '0';
         out_c <= '0';
         out_d <= '0';         

         case state is 
            when s_waiting =>
               counter := 0;

               if pattern_a = '1' and pattern_b = '0' and pattern_c = '0' then
                  pattern <= pattern_a;
                  state <= s_print_p;
               elsif pattern_b = '1'and pattern_a = '0' and pattern_c = '0' then
                  pattern <= pattern_b;
                  state <= s_print_p;
               elsif pattern_c = '1'and pattern_a = '0' and pattern_b = '0' then
                  pattern <= pattern_c;
                  state <= s_print_p;
               end if;


            when s_print_p =>
               busy <= '1';
               case pattern is 
                  when pattern_a =>
                     out_a <= c_out_a_p_a(counter); 
                     out_b <= c_out_b_p_a(counter); 
                     out_c <= c_out_c_p_a(counter); 
                     out_d <= c_out_d_p_a(counter); 
                  
                  when pattern_b =>
                  
                     out_a <=c_out_a_p_b(counter); 
                     out_b <=c_out_b_p_b(counter); 
                     out_c <=c_out_c_p_b(counter); 
                     out_d <=c_out_d_p_b(counter); 
                  
                  when pattern_c =>
                     out_a <=c_out_a_p_c(counter);  
                     out_b <=c_out_b_p_c(counter);  
                     out_c <=c_out_c_p_c(counter); 
                     out_d <=c_out_d_p_c(counter);  
               end case;

               if counter = 6 then
                  state <= s_waiting;
               else
                  counter := counter + 1;
               end if;
         end case;
         
         if reset_n = '0' then
            state   <= s_waiting;
            counter := 0;
         end if;
      end if;


   end process p_main;


end architecture rtl;



   -- SYNTAX HELP:
   --
   -- create own defined type
   -- type t_main_state is (s_idle, s_state1, s_state2, ...);
   --
   -- convert from integer to 4 bit std_logic_vector:
   -- signal example_integer        : integer range 0 to 15;
   -- signal example_4_bit_vector   : std_logic_vector(3 downto 0);
   -- ...
   -- example_4_bit_vector    <= std_logic_vector(to_unsigned(example_integer,example_4_bit_vector'length));

   -- Convert to integer from 4 bit vector:
   -- example_integer         <= to_integer(unsigned(example_4_bit_vector));